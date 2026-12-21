package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.OrderedPowerSums;

/**
 * A340044 Numbers that are the sum of a square s and a fourth power t such that 0 &lt; s &lt;= t.
 * @author Gregory Morse
 */
public class A340044 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A340044() {
    super(Z::square, k -> k.pow(4), false);
  }
}
