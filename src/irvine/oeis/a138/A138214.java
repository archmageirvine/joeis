package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A138214 G.f.: A(x) = 1 + x*(1 + x*(1 + x*(...(1 + x*(...)^(4n))...)^12)^8)^4.
 * @author Gregory Morse
 */
public class A138214 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A138214() {
    super(0, k -> Z.valueOf(4L * k));
  }
}
