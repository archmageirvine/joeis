package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.a005.A005329;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A385355 Triangular array read by rows: T(n,k) is the number of n X n matrices A over GF(2) such that the dimension of the null space of A^n is equal to k, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A385355 extends BaseTriangle {

  private final A005329 mFactorial = new A005329();

  @Override
  public Z triangleElement(final int n, final int k) {
    // Fitting decomposition: |GL(n,2)| times 2^(k(k-1)) / |GL(k,2)|.
    return mFactorial.a(n).divide(mFactorial.a(k)).shiftLeft(((long) n * (n - 1) + (long) k * (k - 1)) / 2);
  }
}
