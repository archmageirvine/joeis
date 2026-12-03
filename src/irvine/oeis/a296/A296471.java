package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296471 Decimal expansion of ratio-sum for A295947; see Comments.
 * @author Gregory Morse
 */
public class A296471 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296471() {
    super(1, 1, 2, 4, new int[] {1, 3, 5},
      (n, b) -> b.apply(n));
  }
}
