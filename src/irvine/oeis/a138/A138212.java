package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A138212 G.f.: A(x) = 1 + x*(1 + x*(1 + x*(...(1 + x*(...)^(2n))...)^6)^4)^2.
 * @author Gregory Morse
 */
public class A138212 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A138212() {
    super(0, k -> Z.valueOf(2L * k));
  }
}
