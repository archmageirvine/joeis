package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.oeis.recur.OverpartitionConvolutionSequence;

/**
 * A335651 a(n) is the sum, over all overpartitions of n, of the non-overlined parts.
 * @author Gregory Morse
 */
public class A335651 extends OverpartitionConvolutionSequence {

  /** Construct the sequence. */
  public A335651() {
    super(1, 1, n -> n == 0 ? 0 : Functions.SIGMA1.l(n));
  }
}
