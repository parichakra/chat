package com.markib.chat.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Conversation extends BaseEntity {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_one_id")
    private User userOne;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_two_id")
    private User userTwo;

}
