package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296482 Decimal expansion of limiting power-ratio for A295952; see Comments.
 * @author Gregory Morse
 */
public class A296482 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296482() {
    super(1, 1, 1, 5, new int[] {2, 3, 4},
      (n, b) -> b.apply(n));
  }
}
