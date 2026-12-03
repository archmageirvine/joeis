package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296453 Decimal expansion of limiting power-ratio for A296251; see Comments.
 * @author Gregory Morse
 */
public class A296453 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296453() {
    super(2, 1, 1, 2, new int[] {3, 4},
      (n, b) -> b.apply(n - 1).square());
  }
}
