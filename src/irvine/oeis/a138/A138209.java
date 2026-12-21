package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A138209 G.f.: A(x) = 1 + x*(1 + x*(1 + x*(...(1 + x*(...)^(-3n) )...)^-9)^-6)^-3.
 * @author Gregory Morse
 */
public class A138209 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A138209() {
    super(0, k -> Z.valueOf(-3L * k));
  }
}
