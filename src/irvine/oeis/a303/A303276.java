package irvine.oeis.a303;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A303276 Decimal expansion of the value of 1 US gallon in liters.
 * @author Georg Fischer
 */
public class A303276 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A303276() {
    super(new BigDecimal("0.254").pow(3).multiply(BigDecimal.valueOf(231)));
  }
}
