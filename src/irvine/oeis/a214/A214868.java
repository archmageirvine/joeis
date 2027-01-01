package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A214868 Triangle T read by rows: T(n,0) = T(n,n) = 1 for n&gt;=0, for n&gt;=2 and 1&lt;=k&lt;=n-1, T(n,k) = T(n-1,k-1) + T(n-1,k) if k = [n/2] or k = [(n+1)/2], else T(n,k) = T(n-1,k-1) + T(n-2,k-1) + T(n-1,k).
 * @author Gregory Morse
 */
public class A214868 extends Triangle {

  /** Construct the sequence. */
  public A214868() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return Z.ONE;
    }
    final Z sum = get(n - 1, k - 1).add(get(n - 1, k));
    return k == n / 2 || k == (n + 1) / 2 ? sum : sum.add(get(n - 2, k - 1));
  }
}
