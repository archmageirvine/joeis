package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296499 Decimal expansion of ratio-sum for A294546; see Comments.
 * @author Gregory Morse
 */
public class A296499 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296499() {
    super(1, 1, 1, 2, new int[] {3},
      (n, b) -> b.apply(n - 1).add(n));
  }
}
