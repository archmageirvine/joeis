package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296486 Decimal expansion of limiting power-ratio for A295960; see Comments.
 * @author Gregory Morse
 */
public class A296486 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296486() {
    super(1, 1, 1, 3, new int[] {2, 4, 5},
      (n, b) -> b.apply(n).subtract(1));
  }
}
