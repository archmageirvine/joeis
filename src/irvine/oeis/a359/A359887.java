package irvine.oeis.a359;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359887 Square array A(n, k), n, k &gt; 0, read by antidiagonals; A(n, k) is the numerator of the unique rational q such that for any m, floor(2^m/n) AND floor(2^m/k) = floor(q*2^m) (where AND denotes the bitwise AND operator); see A359888 for the denominators.
 * @author Gregory Morse
 */
public class A359887 extends Sequence1 {

  private final boolean mDenominator;
  private int mN = 0;
  private int mK = 0;

  protected A359887(final boolean denominator) {
    mDenominator = denominator;
  }

  private Q and(final int n, final int k) {
    if (n == 1 || k == 1) {
      return n == k ? Q.ONE : Q.ZERO;
    }
    // After stripping powers of two the pair of remainders is periodic.
    final int prefix = Math.max(Integer.numberOfTrailingZeros(n), Integer.numberOfTrailingZeros(k));
    long r = 1;
    long s = 1;
    Z digits = Z.ZERO;
    for (int j = 0; j < prefix; ++j) {
      digits = digits.multiply2().add((2 * r / n) & (2 * s / k));
      r = 2 * r % n;
      s = 2 * s % k;
    }
    final Z start = digits;
    final long u = r;
    final long v = s;
    int period = 0;
    do {
      digits = digits.multiply2().add((2 * r / n) & (2 * s / k));
      r = 2 * r % n;
      s = 2 * s % k;
      ++period;
    } while (r != u || s != v);
    return new Q(digits.subtract(start), Z.ONE.shiftLeft(period).subtract(1).shiftLeft(prefix));
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    final Q q = and(mN + 1 - mK, mK);
    return mDenominator ? q.den() : q.num();
  }

  /** Construct the sequence. */
  public A359887() {
    this(false);
  }
}
