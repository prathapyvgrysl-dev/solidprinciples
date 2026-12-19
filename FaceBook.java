package com.solidprinciples.liskovsubprinc.after;

public class FaceBook implements SocialMedia,PostMediaManager,SocialVideoCallManager{
    @Override
    public void publishPost(Object post) {

    }

    @Override
    public void chatWithFriend() {

    }

    @Override
    public void sendPhotosAndVideos() {

    }

    @Override
    public void groupVideoCall(String... users) {

    }
}
