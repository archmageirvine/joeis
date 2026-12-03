package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296475 Decimal expansion of ratio-sum for A295949; see Comments.
 * @author Gregory Morse
 */
public class A296475 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296475() {
    super(1, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n));
  }
}
