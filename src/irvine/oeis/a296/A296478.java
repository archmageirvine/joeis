package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296478 Decimal expansion of limiting power-ratio for A295950; see Comments.
 * @author Gregory Morse
 */
public class A296478 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296478() {
    super(1, 1, 1, 4, new int[] {2, 3, 5},
      (n, b) -> b.apply(n));
  }
}
