package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.oeis.recur.OverpartitionConvolutionSequence;

/**
 * A335666 a(n) is the sum, over all overpartitions of n, of the overlined parts.
 * @author Gregory Morse
 */
public class A335666 extends OverpartitionConvolutionSequence {

  /** Construct the sequence. */
  public A335666() {
    super(1, 1, n -> n == 0 ? 0 : Functions.SIGMA1.l(n) - ((n & 1) == 0 ? 2 * Functions.SIGMA1.l(n / 2) : 0));
  }
}
