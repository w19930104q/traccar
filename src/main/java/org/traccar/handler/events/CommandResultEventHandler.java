/*
 * Copyright 2016 - 2024 Anton Tananaev (anton@traccar.org)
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
package org.traccar.handler.events;

import org.traccar.model.Event;
import org.traccar.model.Position;
import org.traccar.model.SentCommand;
import org.traccar.database.CommandsManager;

import jakarta.inject.Inject;

public class CommandResultEventHandler extends BaseEventHandler {

    private final CommandsManager commandsManager;

    @Inject
    public CommandResultEventHandler(CommandsManager commandsManager) {
        this.commandsManager = commandsManager;
    }

    @Override
    public void onPosition(Position position, Callback callback) {
        Object commandResult = position.getAttributes().get(Position.KEY_RESULT);
        if (commandResult != null) {
            SentCommand sentCommand = commandsManager.acknowledgeCommand(
                    position.getDeviceId(), (String) commandResult);

            Event event = new Event(Event.TYPE_COMMAND_RESULT, position);
            event.set(Position.KEY_RESULT, (String) commandResult);
            if (sentCommand != null) {
                event.setSentCommandId(sentCommand.getId());
            }
            callback.eventDetected(event);
        }
    }

}
