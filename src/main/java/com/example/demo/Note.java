package com.example.demo;

import java.util.List;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Note {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String content;

  public Note() {}
  public Note(String content) { this.content = content; }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }

  private boolean executeRegex (String regex) {
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(this.content != null ? this.content : "");
    return matcher.find();
  }

  private List<String> extract(String regex, List<String> result) {
    if (this.content == null) return result;
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(this.content);
    while (matcher.find()) {
      result.add(matcher.group());
    }
    return result;
  }
  
  public boolean hasUrl() {
    String urlRegex = "(https?://\\S+)";
    return this.executeRegex(urlRegex);
  }

  public boolean hasHashtag() {
    String hashtagRegex = "(#\\w+)";
    return this.executeRegex(hashtagRegex);
  }

  public boolean hasMention() {
    String mentionRegex = "(@\\w+)";
    return this.executeRegex(mentionRegex);
  }

  public boolean hasEmoji() {
    String emojiRegex = "([\\u2700-\\u27BF])";
    return this.executeRegex(emojiRegex);
  }

  public boolean isValid(int maxLength) {
    return this.content != null && !this.content.isBlank() && this.content.length() <= maxLength;
  }

  public List<String> extractHashtags() {
    List<String> hashtags = new ArrayList<>();
    return this.extract("(#\\w+)", hashtags);
  }

  public List<String> extractMentions() {
    List<String> mentions = new ArrayList<>();
    return this.extract("(@\\w+)", mentions);
  }
}
