package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162818 Strictly positive numbers n such that (42*n)/(42+n) is an integer.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162818 extends FiniteSequence {

  /** Construct the sequence. */
  public A162818() {
    super(1, FINITE, IntegralQuotients.row(42, 1, false));
  }
}
