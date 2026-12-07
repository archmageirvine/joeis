package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296845 Decimal expansion of limiting power-ratio for A296843; see Comments.
 * @author Gregory Morse
 */
public class A296845 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296845() {
    super(1, 1, 1, 2, new int[] {3, 4, 5, 6},
      (n, b) -> b.apply(n + 1));
  }
}
