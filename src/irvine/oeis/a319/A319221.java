package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A319221 Number of ordered ways of writing n-th triangular number as a sum of n squares.
 * @author Gregory Morse
 */
public class A319221 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A319221() {
    super(0, 2, 0, true, n -> n, n -> Functions.TRIANGULAR.l(n));
  }
}
