package irvine.oeis.a199;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A199333 Triangle read by rows: T(n,0) = T(n,n) = 1, 0 &lt; k &lt; n: T(n,k) = smallest prime not less than T(n-1,k) + T(n-1,k-1).
 * @author Gregory Morse
 */
public class A199333 extends Triangle {

  /** Construct the sequence. */
  public A199333() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    return k > n / 2 ? get(n, n - k) : Functions.NEXT_PRIME.z(get(n - 1, k - 1).add(get(n - 1, k)).subtract(1));
  }
}
