package irvine.oeis.a337;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001222;

/**
 * A337455 Numbers of the form m + bigomega(m) with m a positive integer.
 * @author Gregory Morse
 */
public class A337455 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private final Sequence mCounts;
  private long mN = 0;

  protected A337455(final Sequence counts) {
    mCounts = counts;
  }

  /** Construct the sequence. */
  public A337455() {
    this(new A001222());
  }

  @Override
  public Z next() {
    while (mPending.isEmpty() || mPending.first().compareTo(mN) > 0) {
      mPending.add(mCounts.next().add(++mN));
    }
    return mPending.pollFirst();
  }
}
