package com.solidprinciples.liskovsubprinc.before;

public abstract class SocialMedia {

    // Supports WhatsApp, FaceBook and Instagram
    public abstract void chatWithFriend();

    // Supports  FaceBook and Instagram
    public abstract void publishPost(Object post);

    // Supports WhatsApp, FaceBook and Instagram
    public abstract void sendPhotsAndVideos();

    // Supports WhatsApp, FaceBook
    public abstract void groupVideoCall(String... users);


}
