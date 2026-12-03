package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296426 Decimal expansion of ratio-sum for A296251; see Comments.
 * @author Gregory Morse
 */
public class A296426 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296426() {
    super(2, 1, 1, 2, new int[] {3, 4},
      (n, b) -> b.apply(n - 1).square());
  }
}
