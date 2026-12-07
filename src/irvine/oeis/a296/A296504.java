package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296504 Decimal expansion of limiting power-ratio for A294553; see Comments.
 * @author Gregory Morse
 */
public class A296504 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296504() {
    super(1, 1, 1, 2, new int[] {3},
      (n, b) -> b.apply(n - 1).add(b.apply(n - 2)).subtract(n));
  }
}
