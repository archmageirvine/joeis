package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A298172 Decimal expansion of limiting power-ratio for A296776; see Comments.
 * @author Gregory Morse
 */
public class A298172 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A298172() {
    super(2, 1, 1, 3, new int[] {2, 4, 5},
      (n, b) -> b.apply(n).add(Z.valueOf(2).multiply(n)));
  }
}
