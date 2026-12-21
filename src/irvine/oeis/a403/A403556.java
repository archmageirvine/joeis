package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A403556 a(n) is the smallest number k, for which it holds (Sum_{d|k} rad(d)) / rad(k) = n, where rad = A007947.
 * @author Sean A. Irvine
 */
public class A403556 extends Sequence1 {

  private final LongDynamicLongArray mFirsts = new LongDynamicLongArray();
  private long mN = 0;
  private long mM = 0;

  @Override
  public Z next() {
    ++mN;
    while (mFirsts.get(mN) == 0) {
      final Z sum = Integers.SINGLETON.sumdiv(++mM, Functions.RAD::z);
      final Z r = Functions.RAD.z(mM);
      final Z[] qr = sum.divideAndRemainder(r);
      if (qr[1].isZero()) {
        final long q = qr[0].longValueExact();
        if (mFirsts.get(q) == 0) {
          mFirsts.set(q, mM);
        }
      }
    }
    return Z.valueOf(mFirsts.get(mN));
  }
}
