package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296456 Decimal expansion of limiting power-ratio for A296266; see Comments.
 * @author Gregory Morse
 */
public class A296456 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296456() {
    super(2, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n - 2).multiply(b.apply(n)));
  }
}
