package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296457 Decimal expansion of limiting power-ratio for A296272; see Comments.
 * @author Gregory Morse
 */
public class A296457 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296457() {
    super(2, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n - 1).multiply(b.apply(n)));
  }
}
