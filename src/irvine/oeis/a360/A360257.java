package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.HashMap;
import java.util.Map;

/**
 * A360257 a(1) = 1; for n &gt; 1, a(n) is the number of preceding terms having the same sum of divisors as a(n-1).
 * @author Gregory Morse
 */
public class A360257 extends Sequence1 {

  private final Map<Z, Z> mCounts = new HashMap<>();
  private Z mLastSigma;

  @Override
  public Z next() {
    final Z term = mLastSigma == null ? Z.ONE : mCounts.get(mLastSigma);
    mLastSigma = Functions.SIGMA1.z(term);
    mCounts.merge(mLastSigma, Z.ONE, Z::add);
    return term;
  }

  /** Construct the sequence. */
  public A360257() {
    super();
  }
}
