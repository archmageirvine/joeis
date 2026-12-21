package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A121587 G.f.: A(x) = 1+x*(1+x*(1+x*(...(1+x*(...)^(-n) )...)^-3)^-2)^-1.
 * @author Gregory Morse
 */
public class A121587 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A121587() {
    super(0, k -> Z.valueOf(-k));
  }
}
