package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296497 Decimal expansion of ratio-sum for A294541; see Comments.
 * @author Gregory Morse
 */
public class A296497 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296497() {
    super(1, 1, 1, 2, new int[] {3},
      (n, b) -> b.apply(n - 1));
  }
}
