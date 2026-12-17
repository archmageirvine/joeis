package irvine.oeis.a213;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A213613 Decimal expansion of the duration of the Gregorian year in SI seconds.
 * @author Georg Fischer
 */
public class A213613 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A213613() {
    super(BigDecimal.valueOf(365 * 400 + 97).multiply(BigDecimal.valueOf(86400 / 400)));
  }
}
