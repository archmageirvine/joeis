package irvine.oeis.a126;

import irvine.math.z.Z;

/**
 * A126576 a(n) = denominator of the sum of reciprocals of the terms in n-th row of triangle A126571.
 * @author Gregory Morse
 */
public class A126576 extends A126575 {

  @Override
  public Z next() {
    super.next();
    return mSum.den();
  }
}
