package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A058385 Number of essentially parallel series-parallel networks with n unlabeled edges, multiple edges not allowed.
 * @author Sean A. Irvine
 */
public class A058385 extends EulerTransform {

  /** Construct the sequence. */
  public A058385() {
    super(0, 0);
  }

  @Override
  protected Z advance() {
    return mN == 1 ? Z.ONE : Z.ZERO;
  }

  @Override
  public Z next() {
    // At n = 2 exclude the parallel pair. Restore singletons of the
    // newly determined size in the Euler transform for subsequent steps.
    final Z total = super.next();
    if (mN <= 1) {
      return total;
    }
    final Z t = mN == 2 ? total.subtract(1) : total;
    mAs.set(mN, t);
    mCs.set(mN, mCs.get(mN).add(t.multiply(mN)));
    mBs.set(mN, total.add(t));
    return t;
  }
}
