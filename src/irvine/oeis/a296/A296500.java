package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296500 Decimal expansion of limiting power-ratio for A294546; see Comments.
 * @author Gregory Morse
 */
public class A296500 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296500() {
    super(1, 1, 1, 2, new int[] {3},
      (n, b) -> b.apply(n - 1).add(n));
  }
}
