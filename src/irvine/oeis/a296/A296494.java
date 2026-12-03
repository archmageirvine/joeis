package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296494 Decimal expansion of limiting power-ratio for A296555; see Comments.
 * @author Gregory Morse
 */
public class A296494 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296494() {
    super(1, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n).add(n));
  }
}
