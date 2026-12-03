package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296430 Decimal expansion of ratio-sum for A296272; see Comments.
 * @author Gregory Morse
 */
public class A296430 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296430() {
    super(2, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n - 1).multiply(b.apply(n)));
  }
}
