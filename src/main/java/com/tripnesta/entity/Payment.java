package com.tripnesta.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Payment")
@NoArgsConstructor
@Getter
@Setter
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID paymentId;
	
	@ManyToOne
	@JoinColumn(name = "booking_id")
	private Booking bookingId;
	
	@Column(name = "razorpay_order_id")
	private Long razorpayOrderId;
	
	@Column(name = "razorpay_payment_id")
	private Long razorpayPaymentId;
	
	@Column(name = "amount",length = 30)
	private Double amount;
	
	@Column(name = "payment_method")
	@Enumerated(EnumType.STRING)
	private PaymentMethod paymentMethod;
	
	@Column(name = "payment_date")
	private LocalDate paymentDate;
}
