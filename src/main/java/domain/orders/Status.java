package domain.orders;

import java.io.Serializable;

public enum Status implements Serializable {
    RECEIVED, PREPARING, DELIVERING, DELIVERED, CANCELLED, DENIED;
}
