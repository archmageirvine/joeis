package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A095793 G.f.: A(x) = 1+x*(1+x*(1+x*(...(1+x*(...)^n)...)^3)^2)^1.
 * @author Gregory Morse
 */
public class A095793 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A095793() {
    super(0, k -> Z.valueOf(k));
  }
}
