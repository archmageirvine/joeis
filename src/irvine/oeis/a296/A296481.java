package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296481 Decimal expansion of ratio-sum for A295952; see Comments.
 * @author Gregory Morse
 */
public class A296481 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296481() {
    super(1, 1, 1, 5, new int[] {2, 3, 4},
      (n, b) -> b.apply(n));
  }
}
