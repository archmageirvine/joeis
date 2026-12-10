package irvine.oeis.a087;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087672 Numbers m representable as m = k^2 - (reversal of k)^2 for at least two different values of k.
 * @author Sean A. Irvine
 */
public class A087672 extends Sequence1 {

  private final TreeMap<Z, Long> mCounts = new TreeMap<>();
  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      while (mCounts.isEmpty() || mCounts.firstKey().multiply(10).compareTo(Z.valueOf(mN).square()) > 0) {
        final Z s = Z.valueOf(mN).square();
        final Z r = Functions.REVERSE.z(mN).square();
        final Z d = s.subtract(r);
        if (d.signum() > 0) {
          mCounts.merge(d, 1L, Long::sum);
        }
        ++mN;
      }
      final Map.Entry<Z, Long> e = mCounts.pollFirstEntry();
      if (e.getValue() >= 2) {
        return e.getKey();
      }
    }
  }
}
