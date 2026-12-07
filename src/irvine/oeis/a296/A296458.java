package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296458 Decimal expansion of limiting power-ratio for A296278; see Comments.
 * @author Gregory Morse
 */
public class A296458 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296458() {
    super(3, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n - 2).multiply(b.apply(n - 1)).multiply(b.apply(n)));
  }
}
