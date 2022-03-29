package com.biit.drools.plugin;

import com.biit.kafkaclient.KafkaProducerClient;
import com.biit.plugins.BasePlugin;
import com.biit.plugins.interfaces.IPlugin;
import com.biit.utils.interfaces.Identifiable;
import java.util.Date;
import org.pf4j.Extension;

@Extension
public class KafkaDrools extends BasePlugin implements IPlugin {
  private static final String NAME = "kafka-drools";
  
  public static final String TOPIC_NAME = "NextBestAction";
  
  public String getPluginName() {
    return "kafka-drools";
  }
  
  public void methodSendNextBestAction(String processId, String nextBestAction) {
    NextBestAction generatedEvent = new NextBestAction(processId, new Date());
    generatedEvent.setAction(nextBestAction);
    KafkaProducerClient.send("NextBestAction", (Identifiable)generatedEvent);
  }
}
