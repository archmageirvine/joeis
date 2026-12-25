package irvine.oeis.a331;

import irvine.math.z.Z;

/**
 * A331902 T(n, k) = floor(n/m) where m is the least positive integer such that floor(n/m) = floor(k/m). Square array read by antidiagonals, for n &gt;= 0 and k &gt;= 0.
 * @author Gregory Morse
 */
public class A331902 extends A331886 {

  @Override
  public Z matrixElement(final int n, final int k) {
    return Z.valueOf(n / firstEqual(n, k));
  }
}
