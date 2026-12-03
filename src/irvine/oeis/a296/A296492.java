package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296492 Decimal expansion of limiting power-ratio for A294170; see Comments.
 * @author Gregory Morse
 */
public class A296492 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296492() {
    super(2, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n).add(Z.valueOf(2).multiply(n)));
  }
}
