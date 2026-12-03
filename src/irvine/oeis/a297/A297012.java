package irvine.oeis.a297;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A297012 Decimal expansion of ratio-sum for A297011; see Comments.
 * @author Gregory Morse
 */
public class A297012 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A297012() {
    super(1, 2, 3, 5, new int[] {1, 2, 4},
      (n, b) -> b.apply(n).negate());
  }
}
