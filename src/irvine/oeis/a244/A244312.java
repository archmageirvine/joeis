package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A244312 Triangle read by rows: T(n,k) is the number of single loop solutions formed by n proper arches (connecting odd vertices to even vertices in the range 1 to 2n) above the x axis, k of which connect an odd vertex to a higher even vertex, with a rainbow of n arches below the x axis.
 * @author Gregory Morse
 */
public class A244312 extends Triangle {

  /** Construct the sequence. */
  public A244312() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    final int shift = n & 1;
    return get(n - 1, k).multiply(k + 1 - shift).add(get(n - 1, k - 1).multiply(n - k + shift));
  }
}
