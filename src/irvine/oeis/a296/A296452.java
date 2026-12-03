package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296452 Decimal expansion of limiting power-ratio for A296245; see Comments.
 * @author Gregory Morse
 */
public class A296452 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296452() {
    super(2, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n).square());
  }
}
