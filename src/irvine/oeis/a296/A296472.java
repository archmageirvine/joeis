package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296472 Decimal expansion of limiting power-ratio for A295947; see Comments.
 * @author Gregory Morse
 */
public class A296472 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296472() {
    super(1, 1, 2, 4, new int[] {1, 3, 5},
      (n, b) -> b.apply(n));
  }
}
