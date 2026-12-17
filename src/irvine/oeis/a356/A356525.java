package irvine.oeis.a356;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A356525 Decimal expansion of number of Pascals (Pa) in 1 millimeter of mercury (mmHg).
 * @author Georg Fischer
 */
public class A356525 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A356525() {
    super(new BigDecimal("9.80665").multiply(new BigDecimal("13.5951")));
  }
}
