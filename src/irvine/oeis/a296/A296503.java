package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296503 Decimal expansion of ratio-sum for A294553; see Comments.
 * @author Gregory Morse
 */
public class A296503 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296503() {
    super(1, 1, 1, 2, new int[] {3},
      (n, b) -> b.apply(n - 1).add(b.apply(n - 2)).subtract(n));
  }
}
