package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a031.A031286;

/**
 * A304368 Numbers n with additive persistence = 3.
 * @author Georg Fischer
 */
public class A304368 extends Sequence1 {

  private final A031286 mPersistence = new A031286();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!Z.THREE.equals(mPersistence.a(mN)));
    return mN;
  }
}
