package com.chatapp.services;

import com.chatapp.models.ChatRoom;
import com.chatapp.repositories.ChatRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ChatRoomService {
    @Autowired
    private ChatRoomRepository chatRoomRepository;

    public ChatRoom createRoom(ChatRoom chatRoom) {
        return chatRoomRepository.save(chatRoom);
    }

    public List<ChatRoom> getAllRooms() {
        return chatRoomRepository.findAll();
    }

    public Optional<ChatRoom> getRoomById(Long id) {
        return chatRoomRepository.findById(id);
    }

    public Optional<ChatRoom> getRoomByName(String name) {
        return chatRoomRepository.findByName(name);
    }

    public void deleteRoom(Long id) {
        chatRoomRepository.deleteById(id);
    }
}
