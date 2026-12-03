package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296425 Decimal expansion of ratio-sum for A296245; see Comments.
 * @author Gregory Morse
 */
public class A296425 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296425() {
    super(2, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n).square());
  }
}
