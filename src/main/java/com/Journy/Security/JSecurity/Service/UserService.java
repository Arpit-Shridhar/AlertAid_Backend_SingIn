package com.Journy.Security.JSecurity.Service;

import com.Journy.Security.JSecurity.Constant.HelpRequestStatus;
import com.Journy.Security.JSecurity.Constant.HelpType;
import com.Journy.Security.JSecurity.Model.HelpInvitation;
import com.Journy.Security.JSecurity.Model.HelpRequestProviderInvitation;
import com.Journy.Security.JSecurity.Model.ServiceProvider;
import com.Journy.Security.JSecurity.Repo.HelpRequestProviderInvitationRepo;
import com.Journy.Security.JSecurity.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class UserService {
    @Autowired
    private UserRepo repo;

    @Autowired
    private HelpRequestProviderInvitationRepo invitationRepo;

    public ServiceProvider saveUser(ServiceProvider user) {

        return repo.save(user);

    }

    public HelpRequestProviderInvitation handleHelpRequestSubmission(HelpInvitation providerInvitation){

        double reqLat = providerInvitation.getLatitude();
        double reqLon = providerInvitation.getLongitude();

        HelpType expectedProviderType = mapHelpTypeToProviderType(providerInvitation.getProviderType());
        List<ServiceProvider> providers = repo.findByProviderTypeAndAvailable(expectedProviderType, true);

        List<ServiceProvider> nearestProviders = providers.stream()
                .sorted(Comparator.comparingDouble(p -> calculateDistance(
                        reqLat, reqLon, p.getLatitude(), p.getLongitude())))
                .limit(4) // Pick top 4, change to 3 if you want
                .collect(Collectors.toList());


//        for (ServiceProvider provider : nearestProviders) {
//
//            invitationRepo.
//            invitationRepo.setProvider(provider);
//            invitationRepo.setInvitationStatus(InvitationStatus.PENDING);
//            invitationRepo.setInvitedAt(LocalDateTime.now());
//            invitationRepo.save(invitation);
//
//            notifyProvider(provider, request); // via WebSocket or Push
//        }


        if (nearestProviders == null || nearestProviders.isEmpty()) {
            throw new RuntimeException("No service providers available");
        }
        ServiceProvider assignedProvider = nearestProviders.get(0);

        HelpRequestProviderInvitation invitation = new HelpRequestProviderInvitation();
        invitation.setProviderId(assignedProvider.getId());
        invitation.setMobileNo(assignedProvider.getMobileNo());
        invitation.setProviderType(assignedProvider.getProviderType());
        invitation.setName(assignedProvider.getName());
        invitation.setProblem(providerInvitation.getProblem());
        invitation.setStatus(HelpRequestStatus.ASSIGNED);
        invitation.setInvitedAt(LocalDateTime.now());
        invitation.setLatitude(assignedProvider.getLatitude());
        invitation.setLongitude(assignedProvider.getLongitude());

//        request.setStatus(HelpRequestStatus.WAITING_FOR_ACCEPTANCE);
        invitationRepo.save(invitation);
        return invitation;
    }

    private HelpType mapHelpTypeToProviderType(HelpType helpType) {
        switch (helpType) {
            case FUEL: return HelpType.FUEL;
            case REPAIR: return HelpType.REPAIR;
            case MEDICAL: return HelpType.MEDICAL;
            case FOOD: return HelpType.FOOD;
            default: throw new IllegalArgumentException("Unknown HelpType");
        }
    }
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        int R = 6371; // Earth radius (km)
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon/2) * Math.sin(dLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return R * c;
    }
}
