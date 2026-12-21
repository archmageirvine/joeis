package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A138208 G.f.: A(x) = 1 + x*(1 + x*(1 + x*(...(1 + x*(...)^(-2n+1))...)^-5)^-3)^-1.
 * @author Gregory Morse
 */
public class A138208 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A138208() {
    super(0, k -> Z.valueOf(1 - 2L * k));
  }
}
