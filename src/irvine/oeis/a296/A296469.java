package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296469 Decimal expansion of ratio-sum for A295862; see Comments.
 * @author Gregory Morse
 */
public class A296469 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296469() {
    super(1, 1, 1, 3, new int[] {2, 4, 5},
      (n, b) -> b.apply(n));
  }
}
