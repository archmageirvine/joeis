package irvine.oeis.a348;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A348435 Decimal expansion of (2/3)*e in Coulombs, two thirds of the elementary charge.
 * @author Georg Fischer
 */
public class A348435 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A348435() {
    super(new BigDecimal("1.602176634E-19").multiply(BigDecimal.valueOf(2)).divide(BigDecimal.valueOf(3)));
  }
}
