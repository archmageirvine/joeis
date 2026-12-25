package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.oeis.recur.OverpartitionConvolutionSequence;

/**
 * A235792 Total number of parts in all overpartitions of n.
 * @author Gregory Morse
 */
public class A235792 extends OverpartitionConvolutionSequence {

  /** Construct the sequence. */
  public A235792() {
    super(1, 1, n -> n == 0 ? 0 : 2 * Functions.SIGMA0.l(n >>> Integer.numberOfTrailingZeros(n)));
  }
}
