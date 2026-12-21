package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A128319 G.f.: A(x) = 1+x*(1+2x*(1+3x*(...(1+n*x*(...)^3)^3...)^3)^3)^3.
 * @author Gregory Morse
 */
public class A128319 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A128319() {
    super(0, k -> Z.THREE, k -> k + 1);
  }
}
