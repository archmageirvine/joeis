package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A138216 G.f.: A(x) = 1 + x*(1 + x*(1 + x*(...(1 + x*(...)^(6n))...)^18)^12)^6.
 * @author Gregory Morse
 */
public class A138216 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A138216() {
    super(0, k -> Z.valueOf(6L * k));
  }
}
