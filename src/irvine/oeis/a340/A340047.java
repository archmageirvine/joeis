package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.OrderedPowerSums;

/**
 * A340047 Numbers that are the sum of a fourth power s and a square t such that 0 &lt; s &lt; t.
 * @author Gregory Morse
 */
public class A340047 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A340047() {
    super(k -> k.pow(4), Z::square, true);
  }
}
