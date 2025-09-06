package com.Journy.Security.JSecurity.Repo;

import com.Journy.Security.JSecurity.Model.HelpRequestProviderInvitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HelpRequestProviderInvitationRepo extends JpaRepository<HelpRequestProviderInvitation, Long> {
    HelpRequestProviderInvitation save(HelpRequestProviderInvitation invitation);
}
