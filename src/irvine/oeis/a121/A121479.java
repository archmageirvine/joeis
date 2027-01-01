package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A121479 Triangular numbers with more than three distinct prime factors.
 * @author Gregory Morse
 */
public class A121479 extends FilterSequence {

  /** Construct the sequence. */
  public A121479() {
    super(1, new A000217(), n -> !n.isZero() && Functions.OMEGA.i(n) > 3);
  }
}
