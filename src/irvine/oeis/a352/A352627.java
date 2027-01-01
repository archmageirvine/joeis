package irvine.oeis.a352;

import java.util.function.LongBinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A352627 Number of ways to write n as a^2 + 2*b^2 + c^4 + 4*d^4 + c^2*d^2, where a,b,c,d are nonnegative integers.
 * @author Gregory Morse
 */
public class A352627 extends AbstractSequence {

  private final LongBinaryOperator mPair;
  private final int mWeight;
  private final int mCross;
  private int mN;
  private long[] mCounts = new long[0];

  protected A352627(final int offset, final LongBinaryOperator pair, final int weight, final int cross) {
    super(offset);
    mN = offset - 1;
    mPair = pair;
    mWeight = weight;
    mCross = cross;
  }

  protected A352627(final int weight, final int cross) {
    this(0, (a, b) -> a * a + 2 * b * b, weight, cross);
  }

  /** Construct the sequence. */
  public A352627() {
    this(4, 1);
  }

  private void extend() {
    mCounts = new long[Math.multiplyExact(2, mN + 1)];
    for (long a = 0; mPair.applyAsLong(a, 0) < mCounts.length; ++a) {
      for (long b = 0; ; ++b) {
        final long value = mPair.applyAsLong(a, b);
        if (value >= mCounts.length) {
          break;
        }
        ++mCounts[(int) value];
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      extend();
    }
    long count = 0;
    for (long c = 0; c * c * c * c <= mN; ++c) {
      for (long d = 0; ; ++d) {
        final long v = c * c * c * c + mWeight * d * d * d * d + mCross * c * c * d * d;
        if (v > mN) {
          break;
        }
        count += mCounts[mN - (int) v];
      }
    }
    return Z.valueOf(count);
  }
}
