package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296427 Decimal expansion of ratio-sum for A296257; see Comments.
 * @author Gregory Morse
 */
public class A296427 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296427() {
    super(2, 1, 1, 2, new int[] {3},
      (n, b) -> b.apply(n - 2).square());
  }
}
