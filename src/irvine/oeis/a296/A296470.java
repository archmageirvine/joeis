package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296470 Decimal expansion of limiting power-ratio for A295862; see Comments.
 * @author Gregory Morse
 */
public class A296470 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296470() {
    super(1, 1, 1, 3, new int[] {2, 4, 5},
      (n, b) -> b.apply(n));
  }
}
