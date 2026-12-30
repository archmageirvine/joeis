package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A127156 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n starting with exactly k consecutive pyramids. A pyramid in a Dyck path is a factor of the form U^j D^j (j&gt;0), starting at the x-axis. Here U=(1,1) and D=(1,-1). This definition differs from the one in A091866.
 * @author Gregory Morse
 */
public class A127156 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return get(n - 1, 0).add(Functions.CATALAN.z(n)).subtract(Functions.CATALAN.z(n - 1).multiply2());
    }
    return get(n - 1, k).add(get(n - 1, k - 1));
  }
}
