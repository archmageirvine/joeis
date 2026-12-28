package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicLongArray;

/**
 * A087998 a(n) = smallest number x such that sigma(x) = 2x + 2n.
 * @author Sean A. Irvine
 */
public class A087998 extends Sequence0 {

  private final LongDynamicLongArray mFirsts = new LongDynamicLongArray();
  private long mN = -1;
  private long mM = 0;

  @Override
  public Z next() {
    ++mN;
    while (mFirsts.get(mN) == 0) {
      final Z t = Functions.SIGMA1.z(++mM).subtract(2 * mM);
      if (t.isEven() && t.signum() >= 0) {
        final long v = t.divide2().longValueExact();
        if (mFirsts.get(v) == 0) {
          mFirsts.set(v, mM);
        }
      }
    }
    return Z.valueOf(mFirsts.get(mN));
  }
}

