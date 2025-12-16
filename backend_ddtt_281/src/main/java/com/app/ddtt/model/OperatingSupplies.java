package com.app.ddtt.model;


import lombok.Data;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.Table;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;


 
import com.app.ddtt.model.Document;
import com.app.ddtt.model.OperatingSupplies;
import com.app.ddtt.model.Vendor;
import com.app.ddtt.model.OrderAlert;
import com.app.ddtt.model.Inventory;
import com.app.ddtt.model.PurchaseOrder;
import com.app.ddtt.model.Restuarant;
import com.app.ddtt.enums.ItemType;
import com.app.ddtt.converter.ItemTypeConverter;
import com.app.ddtt.converter.DurationConverter;
import com.app.ddtt.converter.UUIDToByteConverter;
import com.app.ddtt.converter.UUIDToStringConverter;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Date;
import java.sql.Timestamp;
import java.sql.Time;
import java.util.List;
import java.util.Objects;

import javax.persistence.AttributeOverride;
import javax.persistence.AttributeOverrides;
import javax.persistence.CascadeType;
import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.DiscriminatorValue;
import javax.persistence.ElementCollection;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Lob;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmMediaStream;

@Entity(name = "OperatingSupplies")
@Table(name = "\"OperatingSupplies\"", schema =  "\"ddtt_118\"")
@Data
                        
public class OperatingSupplies {
	public OperatingSupplies () {   
  }
	  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "\"ItemId\"", nullable = true )
  private Integer itemId;
	  
  @Column(name = "\"ItemName\"", nullable = true )
  private String itemName;
  
	  
  @Column(name = "\"ItemDescription\"", nullable = true )
  private String itemDescription;
  
	  
  @Column(name = "\"ItemImage\"", nullable = true )
  private String itemImage;
  
	  
  @Column(name = "\"ItemType\"", nullable = true )
  private String itemType;
  
  
  
  
   
	
@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"OperatingSuppliesStock\"",
            joinColumns = @JoinColumn( name="\"ItemId\""),
            inverseJoinColumns = @JoinColumn( name="\"InventoryId\""), schema = "\"ddtt_118\"")
private List<Inventory> stock = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"OperatingSuppliesItemimage\"",
            joinColumns = @JoinColumn( name="\"ItemId\""),
            inverseJoinColumns = @JoinColumn( name="\"DocId\""), schema = "\"ddtt_118\"")
private List<Document> itemimage = new ArrayList<>();
  
  
  
  
  
  
  
  
  
  @Override
  public String toString() {
	return "OperatingSupplies [" 
  + "ItemId= " + itemId  + ", " 
  + "ItemName= " + itemName  + ", " 
  + "ItemDescription= " + itemDescription  + ", " 
  + "ItemImage= " + itemImage  + ", " 
  + "ItemType= " + itemType 
 + "]";
	}
	
}
