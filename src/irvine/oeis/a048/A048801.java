package irvine.oeis.a048;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a213.A213357;

/**
 * A048801 E.g.f. A(x) satisfies A(x) = 1 + x * A(exp(x) - 1).
 * @author Sean A. Irvine
 */
public class A048801 extends Sequence0 {

  private final A213357 mSource = new A213357();
  private int mIndex = 0;

  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    ++mIndex;
    return mSource.next().multiply(mIndex);
  }
}
