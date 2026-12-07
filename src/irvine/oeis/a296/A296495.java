package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296495 Decimal expansion of ratio-sum for A294414; see Comments.
 * @author Gregory Morse
 */
public class A296495 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296495() {
    super(1, 1, 1, 3, new int[] {2, 4},
      (n, b) -> b.apply(n - 1).add(b.apply(n - 2)));
  }
}
