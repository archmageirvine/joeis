package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A299032 Number of ordered ways of writing n-th triangular number as a sum of n squares of positive integers.
 * @author Gregory Morse
 */
public class A299032 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A299032() {
    super(0, 2, 1, false, n -> n, n -> Functions.TRIANGULAR.l(n));
  }
}
