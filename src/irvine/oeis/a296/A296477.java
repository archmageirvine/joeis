package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296477 Decimal expansion of ratio-sum for A295950; see Comments.
 * @author Gregory Morse
 */
public class A296477 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296477() {
    super(1, 1, 1, 4, new int[] {2, 3, 5},
      (n, b) -> b.apply(n));
  }
}
