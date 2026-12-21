package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.OrderedPowerSums;

/**
 * A340038 Numbers that are the sum of a square s and a cube t such that 0 &lt; s &lt;= t.
 * @author Gregory Morse
 */
public class A340038 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A340038() {
    super(Z::square, k -> k.pow(3), false);
  }
}
