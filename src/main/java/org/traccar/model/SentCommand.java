/*
 * Copyright 2026 Anton Tananaev (anton@traccar.org)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.traccar.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.traccar.storage.QueryIgnore;
import org.traccar.storage.StorageName;

import java.util.Date;

@StorageName("tc_commands_sent")
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentCommand extends Message {

    public static final String STATUS_QUEUED = "queued";
    public static final String STATUS_SENT = "sent";
    public static final String STATUS_COMPLETED = "completed";
    public static final String STATUS_TIMEOUT = "timeout";
    public static final String STATUS_ERROR = "error";

    private boolean textChannel;

    public boolean getTextChannel() {
        return textChannel;
    }

    public void setTextChannel(boolean textChannel) {
        this.textChannel = textChannel;
    }

    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    private Date sentTime;

    public Date getSentTime() {
        return sentTime;
    }

    public void setSentTime(Date sentTime) {
        this.sentTime = sentTime;
    }

    private Date acknowledgedTime;

    public Date getAcknowledgedTime() {
        return acknowledgedTime;
    }

    public void setAcknowledgedTime(Date acknowledgedTime) {
        this.acknowledgedTime = acknowledgedTime;
    }

    private String result;

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @QueryIgnore
    @Override
    public long getDeviceId() {
        return super.getDeviceId();
    }

    @QueryIgnore
    @Override
    public void setDeviceId(long deviceId) {
        super.setDeviceId(deviceId);
    }

    public static SentCommand fromCommand(Command command) {
        SentCommand sentCommand = new SentCommand();
        sentCommand.setDeviceId(command.getDeviceId());
        sentCommand.setType(command.getType());
        sentCommand.setTextChannel(command.getTextChannel());
        sentCommand.setAttributes(new AttributeMap(command.getAttributes()));
        sentCommand.setStatus(STATUS_QUEUED);
        sentCommand.setSentTime(new Date());
        return sentCommand;
    }

}
