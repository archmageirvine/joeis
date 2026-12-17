package irvine.oeis.a213;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A213612 Decimal expansion of the duration of the Julian year in SI seconds.
 * @author Georg Fischer
 */
public class A213612 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A213612() {
    super(BigDecimal.valueOf(365 * 4 + 1).multiply(BigDecimal.valueOf(86400 / 4)));
  }
}
