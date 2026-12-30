package irvine.oeis.a088;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A088036 Numbers k such that k^3 - 1 is divisible by a cube other than 1.
 * @author Sean A. Irvine
 */
public class A088036 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A088036() {
    super(1, 9, k -> Jaguar.factor(Z.valueOf(k).pow(3).subtract(1)).maxExponent() >= 3);
  }
}
