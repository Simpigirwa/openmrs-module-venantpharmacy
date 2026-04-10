package org.openmrs.module.venantpharmacy.model;

import org.openmrs.BaseOpenmrsData;
import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "venantpharmacy_medicament")
public class Medicament extends BaseOpenmrsData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medicament_id")
    private Integer id;
    
    @Column(name = "uuid", length = 38, nullable = false, unique = true)
    private String uuid;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "code")
    private String code;
    
    @Column(name = "category", nullable = false)
    private String category;
    
    @Column(name = "price")
    private BigDecimal price;
    
    @Column(name = "quantity")
    private Integer quantity;
    
    @Column(name = "hide_item")
    private Boolean hideItem = false;
    
    @Column(name = "retired")
    private Boolean retired = false;
    
    @Override
    public Integer getId() {
        return id;
    }
    
    @Override
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public Boolean getHideItem() {
        return hideItem;
    }
    
    public void setHideItem(Boolean hideItem) {
        this.hideItem = hideItem;
    }
    
    public Boolean getRetired() {
        return retired;
    }
    
    public void setRetired(Boolean retired) {
        this.retired = retired;
    }
}