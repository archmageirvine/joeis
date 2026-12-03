package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296501 Decimal expansion of ratio-sum for A294552; see Comments.
 * @author Gregory Morse
 */
public class A296501 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296501() {
    super(1, 1, 1, 2, new int[] {3},
      (n, b) -> b.apply(n - 1).add(b.apply(n - 2)).add(n));
  }
}
