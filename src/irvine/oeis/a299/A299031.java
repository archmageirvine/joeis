package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A299031 Number of ordered ways of writing n-th triangular number as a sum of n squares of nonnegative integers.
 * @author Gregory Morse
 */
public class A299031 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A299031() {
    super(0, 2, 0, false, n -> n, n -> Functions.TRIANGULAR.l(n));
  }
}
