package com.biit.drools.plugin;

/*-
 * #%L
 * Kafka Drools Plugin
 * %%
 * Copyright (C) 2022 - 2025 BiiT Sourcing Solutions S.L.
 * %%
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 * #L%
 */

import com.biit.eventstructure.event.BasicEvent;

import java.time.LocalDateTime;
import java.util.Date;

public class NextBestAction extends BasicEvent {
  private String action;
  
  public NextBestAction(String id, LocalDateTime creationTime) {
    super(id, creationTime);
  }
  
  public NextBestAction() {}
  
  public String getAction() {
    return this.action;
  }
  
  public void setAction(String action) {
    this.action = action;
  }
}
