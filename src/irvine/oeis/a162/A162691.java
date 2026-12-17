package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162691 Strictly positive numbers k such that 24*k/(24+k) is an integer.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162691 extends FiniteSequence {

  /** Construct the sequence. */
  public A162691() {
    super(1, FINITE, IntegralQuotients.row(24, 1, false));
  }
}
