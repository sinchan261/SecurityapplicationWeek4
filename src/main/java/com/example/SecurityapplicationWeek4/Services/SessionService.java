package com.example.springsecurityproject.Service;

import com.example.springsecurityproject.Entity.Session;
import com.example.springsecurityproject.Entity.UserEntity;
import com.example.springsecurityproject.Repository.SessionInterface;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {
    SessionInterface sessionInterface;

    private final int SESSION_LIMIT = 2;
    public void generateSession(UserEntity user, String refreshToken){
        List<Session> user_list = sessionInterface.findByUser(user);

        if( user_list.size() >=2 ){
               user_list.sort((e1, e2)->{
                   if( e1.getLastUsedAt().isBefore(e2.getLastUsedAt())) return -1;
                   else if( e1.getLastUsedAt().isAfter(e2.getLastUsedAt())) return 1;
                   else return 0;
               });


               Session leastRecentlyUsedSession = user_list.getFirst();
               sessionInterface.delete(leastRecentlyUsedSession);
        }


          Session newSession = Session.builder().userEntity(user)
                  .refreshToken(refreshToken).build();


  sessionInterface.save(newSession);




    }


@Transactional
    public void validate(String refreshToken){
        Session session = sessionInterface.findByRefreshToken(refreshToken).orElseThrow(
                ()->new SessionAuthenticationException("Session not found for refershToken")
        );
           session.setLastUsedAt(LocalDateTime.now());

    }
}
