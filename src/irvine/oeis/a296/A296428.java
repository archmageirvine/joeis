package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296428 Decimal expansion of ratio-sum for A295367; see Comments.
 * @author Gregory Morse
 */
public class A296428 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296428() {
    super(1, 1, 1, 2, new int[] {3, 4},
      (n, b) -> b.apply(n - 1).multiply(b.apply(n - 2)));
  }
}
