package irvine.oeis.a374;

import java.util.HashSet;
import java.util.Set;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A374707 Number of distinct sums i^3 + j^3 for 0&lt;=i&lt;=j&lt;=n.
 * @author Gregory Morse
 */
public class A374707 extends AbstractSequence {

  private final Set<Long> mSums = new HashSet<>();
  private final int mFirst;
  private final int mPower;
  private final int mTerms;
  private int mN;

  /** Construct the sequence. */
  public A374707() {
    this(0, 3, 2);
  }

  protected A374707(final int first, final int power, final int terms) {
    super(first);
    mFirst = first;
    mPower = power;
    mTerms = terms;
    mN = first - 1;
  }

  private void add(final int remaining, final int limit, final long sum) {
    for (int k = mFirst; k <= limit; ++k) {
      final long s = sum + LongUtils.pow(k, mPower);
      if (remaining == 1) {
        mSums.add(s);
      } else {
        add(remaining - 1, k, s);
      }
    }
  }

  @Override
  public Z next() {
    // Only sums with largest base n can be new.
    ++mN;
    add(mTerms - 1, mN, LongUtils.pow(mN, mPower));
    return Z.valueOf(mSums.size());
  }
}
