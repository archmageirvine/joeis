package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296429 Decimal expansion of ratio-sum for A296266; see Comments.
 * @author Gregory Morse
 */
public class A296429 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296429() {
    super(2, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n - 2).multiply(b.apply(n)));
  }
}
