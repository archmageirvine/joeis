package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296496 Decimal expansion of limiting power-ratio for A294414; see Comments.
 * @author Gregory Morse
 */
public class A296496 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296496() {
    super(1, 1, 1, 3, new int[] {2, 4},
      (n, b) -> b.apply(n - 1).add(b.apply(n - 2)));
  }
}
