package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162689 Strictly positive numbers k such that (18*k)/(18+k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162689 extends FiniteSequence {

  /** Construct the sequence. */
  public A162689() {
    super(1, FINITE, IntegralQuotients.row(18, 1, false));
  }
}
