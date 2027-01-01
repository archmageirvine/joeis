package irvine.oeis.a384;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.InfinitaryAliquotSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A384245 Triangle read by rows: T(n, k) for 1 &lt;= k &lt;= n is the largest divisor of k that is an infinitary divisor of n.
 * @author Gregory Morse
 */
public class A384245 extends Sequence1 {

  private final TreeSet<Z> mDivisors = new TreeSet<>();
  private long mN = 0;
  private long mK = 0;

  protected Z select(final long k, final Z d) {
    return d;
  }

  @Override
  public Z next() {
    while (true) {
      if (mK == mN) {
        mK = 0;
        mDivisors.clear();
        mDivisors.addAll(InfinitaryAliquotSequence.infinitaryDivisors(Jaguar.factor(++mN)));
      }
      ++mK;
      for (final Z d : mDivisors.descendingSet()) {
        if (mK % d.longValueExact() == 0) {
          final Z res = select(mK, d);
          if (res != null) {
            return res;
          }
          break;
        }
      }
    }
  }
}
