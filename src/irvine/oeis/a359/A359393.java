package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025581;
import java.util.HashMap;
import java.util.Map;

/**
 * A359393 a(n) is the number of times A025581(n-1) (runs of k..0) occur among terms a(1..n-1).
 * @author Gregory Morse
 */
public class A359393 extends Sequence1 {

  private final A025581 mRuns = new A025581();
  private final Map<Z, Long> mCounts = new HashMap<>();

  @Override
  public Z next() {
    final long count = mCounts.getOrDefault(mRuns.next(), 0L);
    final Z term = Z.valueOf(count);
    mCounts.merge(term, 1L, Long::sum);
    return term;
  }

  /** Construct the sequence. */
  public A359393() {
    super();
  }
}
