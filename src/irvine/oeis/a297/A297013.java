package irvine.oeis.a297;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A297013 Decimal expansion of limiting power-ratio for A297011; see Comments.
 * @author Gregory Morse
 */
public class A297013 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A297013() {
    super(0, 2, 3, 5, new int[] {1, 2, 4},
      (n, b) -> b.apply(n).negate());
  }
}
