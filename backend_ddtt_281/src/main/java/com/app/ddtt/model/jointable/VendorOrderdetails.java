package com.app.ddtt.model.jointable;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmIgnore;
import lombok.Data;
import javax.persistence.*;

import com.app.ddtt.model.Document;
import com.app.ddtt.model.OperatingSupplies;
import com.app.ddtt.model.Vendor;
import com.app.ddtt.model.OrderAlert;
import com.app.ddtt.model.Inventory;
import com.app.ddtt.model.PurchaseOrder;
import com.app.ddtt.model.Restuarant;
import com.app.ddtt.enums.ItemType;
import com.app.ddtt.converter.ItemTypeConverter;

@Entity(name = "VendorOrderdetails")
@Table(schema = "\"ddtt_118\"", name = "\"VendorOrderdetails\"")
@Data
public class VendorOrderdetails{

 	@Id
    @Column(name = "\"Id\"")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
	
	@Column(name = "\"VendorID\"")
	private Integer vendorID;

    
    @Column(name = "\"PurchaseOrderId\"")
    private Integer purchaseOrderId;
 
}