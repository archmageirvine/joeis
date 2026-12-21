package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A120959 G.f.: A(x) = 1+x*(1+x*(1+x*(...(1+x*(...)^(2^n) )...)^8)^4)^2.
 * @author Gregory Morse
 */
public class A120959 extends NestedPowerSeries {

  /** Construct the sequence. */
  public A120959() {
    super(0, k -> Z.ONE.shiftLeft(k));
  }
}
