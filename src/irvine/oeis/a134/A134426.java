package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A134426 Triangle read by rows: T(n,k) is the number of paths of length n in the first quadrant, starting at the origin, ending at height k and consisting of 2 kind of upsteps U=(1,1) (U1 and U2), 3 kind of flatsteps F=(1,0) (F1, F2 and F3) and 1 kind of downsteps D=(1,-1).
 * @author Gregory Morse
 */
public class A134426 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : get(n - 1, k - 1).multiply2().add(get(n - 1, k).multiply(3)).add(get(n - 1, k + 1));
  }
}
