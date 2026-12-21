package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.OrderedPowerSums;

/**
 * A340039 Numbers that are the sum of a cube s and a square t such that 0 &lt; s &lt;= t.
 * @author Gregory Morse
 */
public class A340039 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A340039() {
    super(k -> k.pow(3), Z::square, false);
  }
}
