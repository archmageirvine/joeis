package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A325538 Number of subsets of {1..n} whose product is one more than the sum of their complement.
 * @author Gregory Morse
 */
public class A325538 extends Sequence0 {

  private final int mExtra;
  private int mN = -1;

  protected A325538(final int extra) {
    mExtra = extra;
  }

  /** Construct the sequence. */
  public A325538() {
    this(1);
  }

  // After choosing a prefix with product p, the last element x
  // must satisfy (p+1)x = remaining. To extend by at least two
  // more elements, their least possible values are k and k+1.
  private long count(final int start, final long p, final long remaining) {
    final long x = remaining / (p + 1);
    long sum = x >= start && x <= mN && remaining % (p + 1) == 0 ? 1 : 0;
    for (int k = start; k < mN && p <= (remaining - 2L * k - 1) / k / (k + 1); ++k) {
      sum += count(k + 1, p * k, remaining - k);
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    final long target = mN * (mN + 1L) / 2 + mExtra;
    return Z.valueOf(target == 1 ? 1 : count(1, 1, target));
  }
}
