package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296459 Decimal expansion of limiting power-ratio for A296284; see Comments.
 * @author Gregory Morse
 */
public class A296459 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296459() {
    super(2, 1, 1, 2, new int[] {3},
      (n, b) -> Z.valueOf(n).multiply(b.apply(n - 2)));
  }
}
