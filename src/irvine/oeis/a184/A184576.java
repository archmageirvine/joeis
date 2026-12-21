package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A184576 G.f.: A(x) = 1+x*(1+x*(1+x*(...(1+x*(...)^(4^n) )...)^64)^16)^4.
 * @author Gregory Morse
 */
public class A184576 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A184576() {
    super(0, k -> Z.valueOf(4).pow(k));
  }
}
