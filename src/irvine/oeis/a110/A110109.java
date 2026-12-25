package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A110109 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) is the number of left factors of Schroeder paths, going from (0,0) to (n,k) (a Schroeder path of length 2n is a lattice path from (0,0) to (2n,0) consisting of U=(1,1), D=(1,-1) and H=(2,0) steps and never going below the x-axis).
 * @author Gregory Morse
 */
public class A110109 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == n) {
      return Z.valueOf(1);
    }
    return get(n - 1, k - 1).add(get(n - 1, k + 1)).add(get(n - 2, k));
  }
}
