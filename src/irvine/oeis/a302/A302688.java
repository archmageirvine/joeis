package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A302688 Expansion of 1 + x*(1 + 2*x*(1 + 3*x*(1 + 4*x*(1 + 5*x*(1 + ...)^5)^4)^3)^2).
 * @author Gregory Morse
 */
public class A302688 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A302688() {
    super(0, k -> Z.valueOf(k), k -> k + 1);
  }
}
