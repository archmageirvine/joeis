package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A121588 G.f.: A(x) = 1+x*(1+x*(1+x*(...(1+x*(...)^(-2^n) )...)^-4)^-2)^-1.
 * @author Gregory Morse
 */
public class A121588 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A121588() {
    super(0, k -> Z.NEG_ONE.shiftLeft(k - 1));
  }
}
