package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296480 Decimal expansion of limiting power-ratio for A295951; see Comments.
 * @author Gregory Morse
 */
public class A296480 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296480() {
    super(1, 1, 2, 3, new int[] {1, 4, 5},
      (n, b) -> b.apply(n));
  }
}
