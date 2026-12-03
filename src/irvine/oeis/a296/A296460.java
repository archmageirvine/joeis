package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296460 Decimal expansion of limiting power-ratio for A296288; see Comments.
 * @author Gregory Morse
 */
public class A296460 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296460() {
    super(2, 1, 1, 2, new int[] {3, 4},
      (n, b) -> Z.valueOf(n).multiply(b.apply(n - 1)));
  }
}
