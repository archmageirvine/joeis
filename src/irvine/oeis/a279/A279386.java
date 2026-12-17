package irvine.oeis.a279;

import java.math.BigDecimal;

import irvine.oeis.cons.FiniteDecimalSequence;

/**
 * A279386 Decimal expansion of h^2, where h is the Planck constant in SI units.
 * @author Georg Fischer
 */
public class A279386 extends FiniteDecimalSequence {

  /** Construct the sequence. */
  public A279386() {
    super(new BigDecimal("6.62607015E-34").pow(2));
  }
}
