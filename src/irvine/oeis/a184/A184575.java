package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A184575 G.f.: A(x) = 1+x*(1+x*(1+x*(...(1+x*(...)^(3^n) )...)^27)^9)^3.
 * @author Gregory Morse
 */
public class A184575 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A184575() {
    super(0, k -> Z.valueOf(3).pow(k));
  }
}
