package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A138215 G.f.: A(x) = 1 + x*(1 + x*(1 + x*(...(1 + x*(...)^(5n))...)^15)^10)^5.
 * @author Gregory Morse
 */
public class A138215 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A138215() {
    super(0, k -> Z.valueOf(5L * k));
  }
}
