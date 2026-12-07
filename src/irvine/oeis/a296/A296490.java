package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296490 Decimal expansion of limiting power-ratio for A293358; see Comments.
 * @author Gregory Morse
 */
public class A296490 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296490() {
    super(1, 1, 1, 3, new int[] {2, 4},
      (n, b) -> b.apply(n - 1));
  }
}
