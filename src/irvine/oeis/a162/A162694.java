package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162694 Strictly positive numbers n such that 36*n/(36+n) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162694 extends FiniteSequence {

  /** Construct the sequence. */
  public A162694() {
    super(1, FINITE, IntegralQuotients.row(36, 1, false));
  }
}
