package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A099755 Triangle read by rows: T(n,0)=1, T(n,n)=(2*n-1)!!+1, T(n,k) = 2*(n-k) * T(n-1,k-1) + 2*(k+1)*T(n-1,k).
 * @author Gregory Morse
 */
public class A099755 extends Triangle {

  /** Construct the sequence. */
  public A099755() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    return k == n ? Functions.MULTIFACTORIAL.z(2, 2 * n - 1).add(1) : get(n - 1, k - 1).multiply(n - k).add(get(n - 1, k).multiply(k + 1)).multiply2();
  }
}
