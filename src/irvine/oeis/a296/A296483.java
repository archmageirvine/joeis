package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296483 Decimal expansion of ratio-sum for A295953; see Comments.
 * @author Gregory Morse
 */
public class A296483 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296483() {
    super(1, 1, 1, 3, new int[] {2, 4, 5},
      (n, b) -> b.apply(n).add(1));
  }
}
