package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A125605 Triangle read by rows: T(n,k) = (T(n-1,k-1) + T(n-1,k)) / gcd(T(n-1,k-1), T(n-1,k)).
 * @author Gregory Morse
 */
public class A125605 extends Triangle {

  /** Construct the sequence. */
  public A125605() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return Z.ONE;
    }
    final Z a = get(n - 1, k - 1);
    final Z b = get(n - 1, k);
    return a.add(b).divide(a.gcd(b));
  }
}
