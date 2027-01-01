package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A119663 Triangular numbers with at most two distinct prime factors.
 * @author Gregory Morse
 */
public class A119663 extends FilterSequence {

  /** Construct the sequence. */
  public A119663() {
    super(1, new A000217(), n -> !n.isZero() && Functions.OMEGA.i(n) <= 2);
  }
}
