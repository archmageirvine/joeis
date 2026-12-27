package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A364039 Triangle read by rows: T(n,k) is the number of integer compositions of n with first part k and differences between neighboring parts in {-1,1}.
 * @author Gregory Morse
 */
public class A364039 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == n) {
      return Z.ONE;
    }
    return k == 0 ? Z.ZERO : get(n - k, k - 1).add(get(n - k, k + 1));
  }
}
