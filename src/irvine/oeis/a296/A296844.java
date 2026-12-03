package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296844 Decimal expansion of ratio-sum for A296843; see Comments.
 * @author Gregory Morse
 */
public class A296844 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296844() {
    super(1, 1, 1, 2, new int[] {3, 4, 5, 6},
      (n, b) -> b.apply(n + 1));
  }
}
