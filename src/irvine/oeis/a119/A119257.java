package irvine.oeis.a119;

import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A119257 A permutation of the positive integers formed by reversing the order of the composites within each run of composites (1 and primes are left alone).
 * @author Gregory Morse
 */
public class A119257 extends Sequence1 {

  private final Predicate<Z> mTest;
  private final boolean mBoth;
  private Z mEnd = Z.ZERO;
  private Z mCurrent = Z.ZERO;
  private Z mStart = Z.ONE;

  protected A119257(final Predicate<Z> test, final boolean both) {
    mTest = test;
    mBoth = both;
  }

  /** Construct the sequence. */
  public A119257() {
    this(n -> !n.isOne() && !n.isProbablePrime(), false);
  }

  @Override
  public Z next() {
    if (mCurrent.compareTo(mStart) < 0) {
      mStart = mEnd.add(1);
      mEnd = mStart;
      final boolean type = mTest.test(mStart);
      if (type || mBoth) {
        while (mTest.test(mEnd.add(1)) == type) {
          mEnd = mEnd.add(1);
        }
      }
      mCurrent = mEnd;
    }
    final Z res = mCurrent;
    mCurrent = mCurrent.subtract(1);
    return res;
  }
}
