package com.app.ddtt.function;

import com.app.ddtt.model.Document;
import com.app.ddtt.model.OperatingSupplies;
import com.app.ddtt.model.Vendor;
import com.app.ddtt.model.OrderAlert;
import com.app.ddtt.model.Inventory;
import com.app.ddtt.model.PurchaseOrder;
import com.app.ddtt.model.Restuarant;
import com.app.ddtt.enums.ItemType;
import com.app.ddtt.converter.ItemTypeConverter;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmParameter;
import com.sap.olingo.jpa.metadata.core.edm.mapper.extension.ODataFunction;
import com.app.ddtt.repository.OrderAlertRepository;
import com.app.ddtt.repository.RestuarantRepository;
import com.app.ddtt.repository.PurchaseOrderRepository;
import com.app.ddtt.repository.VendorRepository;
import com.app.ddtt.repository.DocumentRepository;
import com.app.ddtt.repository.OperatingSuppliesRepository;
import com.app.ddtt.repository.InventoryRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

@Component
public class JavaFunctions implements ODataFunction {


    
    
}
   
