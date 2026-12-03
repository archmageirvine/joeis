package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296488 Decimal expansion of limiting power-ratio for A293076; see Comments.
 * @author Gregory Morse
 */
public class A296488 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296488() {
    super(1, 1, 1, 3, new int[] {2, 4},
      (n, b) -> b.apply(n - 2));
  }
}
