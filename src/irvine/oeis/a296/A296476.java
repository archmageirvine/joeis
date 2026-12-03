package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296476 Decimal expansion of limiting power-ratio for A295949; see Comments.
 * @author Gregory Morse
 */
public class A296476 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296476() {
    super(1, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n));
  }
}
