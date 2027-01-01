package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A121478 Triangular numbers with three distinct prime factors.
 * @author Gregory Morse
 */
public class A121478 extends FilterSequence {

  /** Construct the sequence. */
  public A121478() {
    super(1, new A000217(), k -> !k.isZero() && Functions.OMEGA.i(k) == 3);
  }
}
