package irvine.oeis.a262;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A262898 Square array A(row,col) read by antidiagonals: A(1,col) = A045765(col); for row &gt; 1, if A(row-1,col) = 0 then A(row,col) = 0, otherwise A(row,col) = A049820(A(row-1,col)).
 * @author Gregory Morse
 */
public class A262898 extends Sequence1 {

  private final List<Long> mColumns = new ArrayList<>();
  private final Set<Long> mSeen = new HashSet<>();
  private long mK = 0;
  private long mCandidate = 0;
  private int mCol = -1;

  private long start() {
    do {
      ++mCandidate;
      // For k >= 16, tau(k) <= 2 sqrt(k) <= k/2.
      while (mK < Math.max(16, 2 * mCandidate)) {
        ++mK;
        mSeen.add(mK - Functions.SIGMA0.l(mK));
      }
    } while (mSeen.contains(mCandidate));
    return mCandidate;
  }

  @Override
  public Z next() {
    if (mCol < 0) {
      mCol = mColumns.size();
      mColumns.add(start());
    }
    final long n = mColumns.get(mCol);
    mColumns.set(mCol--, n == 0 ? 0 : n - Functions.SIGMA0.l(n));
    return Z.valueOf(n);
  }
}
