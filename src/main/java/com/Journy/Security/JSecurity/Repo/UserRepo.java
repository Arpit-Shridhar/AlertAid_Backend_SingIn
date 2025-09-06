package com.Journy.Security.JSecurity.Repo;

import com.Journy.Security.JSecurity.Constant.HelpType;
import com.Journy.Security.JSecurity.Model.ServiceProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<ServiceProvider, Integer> {

    Optional findByname(String username);
    List<ServiceProvider> findByProviderTypeAndAvailable(HelpType expectedProviderType, boolean b);


}
