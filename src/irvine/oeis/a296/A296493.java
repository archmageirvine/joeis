package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296493 Decimal expansion of ratio-sum for A296555; see Comments.
 * @author Gregory Morse
 */
public class A296493 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296493() {
    super(1, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n).add(n));
  }
}
