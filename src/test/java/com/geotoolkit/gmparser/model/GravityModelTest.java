package com.geotoolkit.gmparser.model;

import com.geotoolkit.gmparser.model.GravityModel.ModelLine;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GravityModelTest {

  @Test
  void readModel_whenCorrectFileNameIsReceived_thenModelIsParsed() throws IOException {
    GravityModel gm = new GravityModel();
    String fileName = "src/main/resources/model/XGM2019e_2159.gfc";
    List<ModelLine> line = gm.readModel(fileName);
    Assertions.assertNotNull(line);
  }

}
