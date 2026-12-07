package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296474 Decimal expansion of limiting power-ratio for A295948; see Comments.
 * @author Gregory Morse
 */
public class A296474 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296474() {
    super(1, 1, 3, 4, new int[] {1, 2, 5},
      (n, b) -> b.apply(n));
  }
}
