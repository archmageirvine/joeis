package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A184577 G.f.: A(x) = 1+x*(1+x*(1+x*(...(1+x*(...)^(5^n) )...)^125)^25)^5.
 * @author Gregory Morse
 */
public class A184577 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A184577() {
    super(0, k -> Z.valueOf(5).pow(k));
  }
}
