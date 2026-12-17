package irvine.oeis.a348;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A348434 Decimal expansion of (1/3)*e in Coulombs, one third of the elementary charge.
 * @author Georg Fischer
 */
public class A348434 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A348434() {
    super(new BigDecimal("1.602176634E-19").divide(BigDecimal.valueOf(3)));
  }
}
