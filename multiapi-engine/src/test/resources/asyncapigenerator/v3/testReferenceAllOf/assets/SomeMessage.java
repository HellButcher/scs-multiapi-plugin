package com.sngular.scsplugin.testreferenceallof.model;

import java.util.Objects;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import com.sngular.scsplugin.testreferenceallof.model.exception.ModelClassException;
import com.sngular.scsplugin.testreferenceallof.model.customvalidator.NotNull;
import javax.validation.Valid;

@JsonDeserialize(builder = SomeMessage.SomeMessageBuilder.class)
public class SomeMessage {

  @JsonProperty(value ="id")
  @NotNull
  private final String id;
  @JsonProperty(value ="type")
  @NotNull
  private final String type;
  @JsonProperty(value ="data")
  @Valid
  @NotNull
  private final SomeMessageData data;

  private SomeMessage(SomeMessageBuilder builder) {
    this.id = builder.id;
    this.type = builder.type;
    this.data = builder.data;

    validateRequiredAttributes();
  }

  public static SomeMessage.SomeMessageBuilder builder() {
    return new SomeMessage.SomeMessageBuilder();
  }

  @JsonPOJOBuilder(buildMethodName = "build", withPrefix = "")
  public static class SomeMessageBuilder {

    private String type = "SomeData";
    private SomeMessageData data;

    public SomeMessage.SomeMessageBuilder id(String id) {
      this.id = id;
      return this;
    }

    public SomeMessage.SomeMessageBuilder data(SomeMessageData data) {
      this.data = data;
      return this;
    }

    public SomeMessage build() {
      SomeMessage someMessage = new SomeMessage(this);
      return someMessage;
    }
  }

  @Schema(name = "id", required = true)
  public String getId() {
    return id;
  }

  @Schema(name = "type", required = true)
  public String getType() {
    return type;
  }

  @Schema(name = "data", required = true)
  public SomeMessageData getData() {
    return data;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SomeMessage someMessage = (SomeMessage) o;
    return Objects.equals(this.id, someMessage.id) && Objects.equals(this.type, someMessage.type) && Objects.equals(this.data, someMessage.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("SomeMessage{");
    sb.append(" id:").append(id).append(",");
    sb.append(" type:").append(type).append(",");
    sb.append(" data:").append(data);
    sb.append("}");
    return sb.toString();
  }

  private void validateRequiredAttributes() {
    boolean satisfiedCondition = true;

    if (!Objects.nonNull(this.id)) {
      satisfiedCondition = false;
    } else if (!Objects.nonNull(this.type)) {
      satisfiedCondition = false;
    } else if (!Objects.nonNull(this.data)) {
      satisfiedCondition = false;
    }

    if (!satisfiedCondition) {
      throw new ModelClassException("SomeMessage");
    }
  }

}
