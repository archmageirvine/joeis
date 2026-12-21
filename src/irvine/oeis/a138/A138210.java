package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A138210 G.f.: A(x) = 1 + x*(1 + x*(1 + x*(...(1 + x*(...)^(-2n) )...)^-6)^-4)^-2.
 * @author Gregory Morse
 */
public class A138210 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A138210() {
    super(0, k -> Z.valueOf(-2L * k));
  }
}
