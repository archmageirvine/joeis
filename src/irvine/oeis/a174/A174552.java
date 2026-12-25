package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A174552 Triangular array T(n,k): The differences in the columns of A174551.
 * @author Gregory Morse
 */
public class A174552 extends Triangle {

  private final A174551 mSource = new A174551();

  @Override
  public Z compute(final int n, final int k) {
    final Z a = mSource.a(n, k);
    return k == n ? a : a.subtract(mSource.a(n, k + 1));
  }
}
