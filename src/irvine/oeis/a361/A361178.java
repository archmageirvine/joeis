package irvine.oeis.a361;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A361178 a(1) = 1, a(2) = 2; for n &gt;= 3, a(n) is the greatest k where a(n-1) + a(n-2) + ... + a(n-k) is prime, or a(n) = -1 if no such k exists.
 * @author Gregory Morse
 */
public class A361178 extends Sequence1 {

  private final List<Z> mSums = new ArrayList<>();
  private final long[] mInitial;

  protected A361178(final long... initial) {
    mInitial = initial.clone();
    mSums.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A361178() {
    this(1, 2);
  }

  @Override
  public Z next() {
    final int n = mSums.size() - 1;
    final Z total = mSums.get(n);
    long term = -1;
    if (n < mInitial.length) {
      term = mInitial[n];
    } else {
      for (int k = n; k > 0; --k) {
        final Z s = total.subtract(mSums.get(n - k));
        if (s.signum() > 0 && s.isProbablePrime()) {
          term = k;
          break;
        }
      }
    }
    mSums.add(total.add(term));
    return Z.valueOf(term);
  }
}
