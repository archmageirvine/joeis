package irvine.oeis;

import java.util.ArrayList;
import java.util.TreeSet;

import irvine.math.z.Z;

/**
 * Distinct ordered nonnegative values of weighted sums or differences of two
 * terms of the same Fibonacci-type sequence starting with 1.
 * @author Gregory Morse
 */
public class FibonacciPairSequence extends AbstractSequence {

  private final int mC;
  private final int mD;
  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mN = 0;
  private int mLast = -1;
  private Z mMin = Z.ZERO;
  private Z mBound = Z.ZERO;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param second second term (1 for Fibonacci, 3 for Lucas)
   * @param c positive coefficient of the first summand
   * @param d signed coefficient of the second summand
   * @param clip replace negative differences by zero rather than discarding them
   */
  public FibonacciPairSequence(final int offset, final int second, final int c, final int d, final boolean clip) {
    super(offset);
    mTerms.add(Z.ONE);
    mTerms.add(Z.valueOf(second));
    mC = c;
    mD = d;
    if (clip) {
      mPending.add(Z.ZERO);
    }
  }

  private Z term(final int n) {
    while (mTerms.size() <= n) {
      final int k = mTerms.size();
      mTerms.add(mTerms.get(k - 1).add(mTerms.get(k - 2)));
    }
    return mTerms.get(n);
  }

  private void extend() {
    final Z x = term(mN).multiply(mC);
    if (mD > 0) {
      for (int k = 0; k <= mN; ++k) {
        mPending.add(x.add(term(k).multiply(mD)));
        mPending.add(term(k).multiply(mC).add(term(mN).multiply(mD)));
      }
      mBound = term(mN + 1).multiply(Math.min(mC, mD));
    } else {
      final Z previous = mMin;
      int k = 0;
      Z diff = x.add(term(k).multiply(mD));
      while (diff.signum() >= 0) {
        mPending.add(diff);
        mMin = diff;
        diff = x.add(term(++k).multiply(mD));
      }
      // When the first negative column advances by one, both bordering
      // diagonals retain their signs by the Fibonacci recurrence. The next
      // row minimum is the sum of the last two, and later minima cannot fall.
      mBound = k > 1 && k == mLast + 1 ? mMin.add(previous) : Z.ZERO;
      mLast = k;
    }
    ++mN;
  }

  @Override
  public Z next() {
    while (mPending.isEmpty() || mPending.first().compareTo(mBound) >= 0) {
      extend();
    }
    return mPending.pollFirst();
  }
}
