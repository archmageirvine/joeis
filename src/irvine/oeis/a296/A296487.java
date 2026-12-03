package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296487 Decimal expansion of ratio-sum for A293076; see Comments.
 * @author Gregory Morse
 */
public class A296487 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296487() {
    super(1, 1, 1, 3, new int[] {2, 4},
      (n, b) -> b.apply(n - 2));
  }
}
