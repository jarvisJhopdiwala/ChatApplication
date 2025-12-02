package io.syphenlm12.chatapplication.resources;

import io.syphenlm12.chatapplication.database.InMemoryDataStore;
import io.syphenlm12.chatapplication.models.requests.CreateChatRoomRequest;
import io.syphenlm12.chatapplication.models.requests.SendMessageRequest;
import io.syphenlm12.chatapplication.models.entities.ChatRoom;
import io.syphenlm12.chatapplication.models.entities.Message;
import io.syphenlm12.chatapplication.repository.impl.ChatRoomRepositoryImpl;
import io.syphenlm12.chatapplication.repository.impl.MessageRepositoryImpl;
import io.syphenlm12.chatapplication.services.ChatRoomService;
import io.syphenlm12.chatapplication.services.MessageService;
import io.syphenlm12.chatapplication.services.impl.ChatRoomServiceImpl;
import io.syphenlm12.chatapplication.services.impl.MessageServiceImpl;
import java.util.List;
import lombok.val;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatResource {

  private final MessageService messageService;
  private final ChatRoomService chatRoomService;

  public ChatResource() {
    val inMemoryDataStore = new InMemoryDataStore();
    val chatRoomRepository = new ChatRoomRepositoryImpl(inMemoryDataStore);
    val messageRepository = new MessageRepositoryImpl(inMemoryDataStore);
    this.chatRoomService = new ChatRoomServiceImpl(chatRoomRepository);
    this.messageService = new MessageServiceImpl(messageRepository, chatRoomRepository);
  }

  @PostMapping("/add/chatroom")
  public ChatRoom addChatRoom(@RequestBody CreateChatRoomRequest request) {
    return chatRoomService.createChatRoom(request);
  }

  @GetMapping("add/participant/{chatRoomId}/{userId}")
  public void addParticipantToChatRoom(@PathVariable String chatRoomId,
      @PathVariable String userId) {
    chatRoomService.addParticipant(chatRoomId, userId);
  }

  @GetMapping("get/chatroom/{chatRoomId}")
  public ChatRoom getChatRoom(@PathVariable String chatRoomId) {
    return chatRoomService.getChatRoom(chatRoomId);
  }

  @PostMapping("/send/message")
  public Message sendMessage(@RequestBody SendMessageRequest request) {
    return messageService.sendMessage(request);
  }

  @GetMapping("/get/messages/{chatRoomId}")
  public List<Message> getMessages(@PathVariable String chatRoomId) {
    return messageService.getMessages(chatRoomId, null);
  }


}