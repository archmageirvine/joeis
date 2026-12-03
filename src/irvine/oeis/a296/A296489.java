package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296489 Decimal expansion of ratio-sum for A293358; see Comments.
 * @author Gregory Morse
 */
public class A296489 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296489() {
    super(1, 1, 1, 3, new int[] {2, 4},
      (n, b) -> b.apply(n - 1));
  }
}
