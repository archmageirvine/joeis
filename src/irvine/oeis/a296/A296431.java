package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296431 Decimal expansion of ratio-sum for A296278; see Comments.
 * @author Gregory Morse
 */
public class A296431 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296431() {
    super(2, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n - 2).multiply(b.apply(n - 1)).multiply(b.apply(n)));
  }
}
