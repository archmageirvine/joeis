package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296454 Decimal expansion of limiting power-ratio for A296257; see Comments.
 * @author Gregory Morse
 */
public class A296454 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296454() {
    super(2, 1, 1, 2, new int[] {3},
      (n, b) -> b.apply(n - 2).square());
  }
}
