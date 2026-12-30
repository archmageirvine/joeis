package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a345.A345197;

/**
 * A357182 Number of integer compositions of n with the same length as their alternating sum.
 * @author Gregory Morse
 */
public class A357182 extends Sequence0 {

  private final int mFactor;
  private final boolean mAbsolute;
  private int mN = -1;

  protected A357182(final int factor, final boolean absolute) {
    mFactor = factor;
    mAbsolute = absolute;
  }

  /** Construct the sequence. */
  public A357182() {
    this(1, false);
  }

  // Let j be the absolute alternating sum. Increasing j by two
  // increases the larger total x by one and decreases y by one,
  // while adding mFactor parts to each group.
  private Z count(final boolean negative) {
    final int j = (mN & 1) == 0 ? 2 : mFactor == 1 ? 3 : 1;
    int x = (mN + j) / 2;
    int y = mN - x;
    int p = (mFactor * j + (negative ? 0 : 1)) / 2;
    int q = mFactor * j - p;
    Z a = A345197.compositions(x, p);
    Z b = A345197.compositions(y, q);
    Z sum = Z.ZERO;
    while (x >= p && y >= q) {
      sum = sum.add(a.multiply(b));
      if (y - 1 < q + mFactor || x + 1 < p + mFactor) {
        break;
      }
      // Ratios of the two stars-and-bars binomial coefficients.
      a = a.multiply(x).divide(p);
      b = b.multiply(y - q).multiply(y - q - 1).divide(y - 1).divide(q);
      if (mFactor == 2) {
        a = a.multiply(x - p).divide(p + 1);
        b = b.multiply(y - q - 2).divide(q + 1);
      }
      ++x;
      --y;
      p += mFactor;
      q += mFactor;
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0 || (mN == 1 && mFactor == 1)) {
      return Z.ONE;
    }
    final Z positive = count(false);
    return mAbsolute ? positive.add(count(true)) : positive;
  }
}
