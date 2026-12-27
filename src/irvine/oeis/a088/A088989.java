package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.a079.A079330;

/**
 * A088989 Denominators of coefficients of odd powers of 1/q in the solution series for Tan[x]/x=1.
 * @author Gregory Morse
 */
public class A088989 extends A079330 {

  @Override
  public Z next() {
    return nextCoefficient().den();
  }
}
