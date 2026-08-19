package com.cm.ContactManager.helpers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Message {
	
	private String content;

	private MsgType type = MsgType.blue;
	
	
	
	
	
	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public MsgType getType() {
		return type;
	}

	public void setType(MsgType type) {
		this.type = type;
	}

	public static Builder builder() {
	    return new Builder();
	}

	public static class Builder {
	    private String content;
	    private MsgType type;
	    
	    public Builder content(String content) {
	        this.content = content;
	        return this;
	    }
	    
	    public Builder type(MsgType type) {
	        this.type = type;
	        return this;
	    }
	    
	    public Message build() {
	        Message message = new Message();
	        message.setContent(this.content);
	        message.setType(this.type);
	        return message;
	    }
	}
	

}
