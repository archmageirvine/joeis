package irvine.oeis.a057;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a189.A189995;

/**
 * A057617 Order of subgroup bP_{m+1} of group Theta_m of h-cobordism classes of smooth homotopy m-spheres defined by those homotopy m-spheres which bound parallelizable (m+1)-manifolds, where m = 2n+1.
 * @author Gregory Morse
 */
public class A057617 extends Sequence0 {

  private final Sequence mOrders = new A189995();
  private long mN = -1;

  @Override
  public Z next() {
    if ((++mN & 1) != 0) {
      return mN == 1 ? Z.ONE : mOrders.next();
    }
    // Kervaire invariant one in dimension 2n+2 (including 126, Lin-Wang-Xu, arXiv:2412.10879).
    return mN <= 62 && ((mN + 2) & (mN + 1)) == 0 ? Z.ONE : Z.TWO;
  }
}
