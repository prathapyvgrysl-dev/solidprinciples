package com.solidprinciples.liskovsubprinc.before;

public class WhatsApp extends SocialMedia{

    @Override
    public void chatWithFriend() {

    }

    @Override
    public void publishPost(Object post) {
     // Not supported  ..Not applicable
    }

    @Override
    public void sendPhotsAndVideos() {

    }

    @Override
    public void groupVideoCall(String... users) {

    }
}
