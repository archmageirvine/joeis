package irvine.oeis.a303;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A303754 a(1) = 1 and for n &gt; 1, a(n) = number of values of k, 2 &lt;= k &lt;= n, with A303753(k) = A303753(n), where A303753 is ordinal transform of cototient, A051953.
 * @author Gregory Morse
 */
public class A303754 extends Sequence1 {

  private final Map<Long, Long> mCounts = new HashMap<>();
  private final Map<Long, Long> mOrdinals = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final long rank = mCounts.merge(mN - Functions.PHI.l(mN), 1L, Long::sum);
    return Z.valueOf(mOrdinals.merge(rank, 1L, Long::sum));
  }
}
