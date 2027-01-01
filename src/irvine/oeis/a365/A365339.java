package irvine.oeis.a365;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000010;

/**
 * A365339 Length of the longest subsequence of 1,...,n on which the Euler totient function phi A000010 is nondecreasing.
 * @author Gregory Morse
 */
public class A365339 extends Sequence1 {

  private final Sequence mSeq;
  private final boolean mDecreasing;
  private final List<Z> mTails = new ArrayList<>();
  private long mN = 0;

  protected A365339(final Sequence seq, final boolean decreasing) {
    mSeq = seq;
    mDecreasing = decreasing;
  }

  /** Construct the sequence. */
  public A365339() {
    this(new A000010(), false);
  }

  protected boolean include(final long n) {
    return true;
  }

  @Override
  public Z next() {
    final Z term = mSeq.next();
    if (include(++mN)) {
      final Z value = mDecreasing ? term.negate() : term;
      // Find the first strictly larger tail so equal terms can extend a subsequence.
      int lo = 0;
      int hi = mTails.size();
      while (lo < hi) {
        final int mid = (lo + hi) >>> 1;
        if (mTails.get(mid).compareTo(value) <= 0) {
          lo = mid + 1;
        } else {
          hi = mid;
        }
      }
      if (lo == mTails.size()) {
        mTails.add(value);
      } else {
        mTails.set(lo, value);
      }
    }
    return Z.valueOf(mTails.size());
  }
}
