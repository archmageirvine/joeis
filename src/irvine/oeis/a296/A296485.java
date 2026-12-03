package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296485 Decimal expansion of ratio-sum for A295960; see Comments.
 * @author Gregory Morse
 */
public class A296485 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296485() {
    super(1, 1, 1, 3, new int[] {2, 4, 5},
      (n, b) -> b.apply(n).subtract(1));
  }
}
