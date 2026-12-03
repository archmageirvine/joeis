package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296851 Decimal expansion of limiting power-ratio for A296849; see Comments.
 * @author Gregory Morse
 */
public class A296851 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296851() {
    super(1, 2, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n));
  }
}
