package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A338334 Number of integer-sided disphenoids (isosceles tetrahedra) with side lengths &lt;= n which can be used to build a kaleidocycle by connecting 6 congruent pieces into a cycle.
 * @author Gregory Morse
 */
public class A338334 extends Sequence1 {

  private final int mGap;
  private long mN = 0;
  private Z mCount = Z.ZERO;

  protected A338334(final int gap) {
    mGap = gap;
  }

  /** Construct the sequence. */
  public A338334() {
    this(0);
  }

  // Six-piece closure criterion, with a <= b <= c.
  static boolean accepts(final long a, final long b, final long c) {
    final Z x = Z.valueOf(a).square();
    final Z y = Z.valueOf(b).square();
    final Z z = Z.valueOf(c).square();
    final Z sum = y.add(z);
    return x.square().multiply(sum.multiply2().subtract(x.multiply(5)))
      .compareTo(z.subtract(y).square().multiply(sum.multiply(8).subtract(x.multiply(11)))) >= 0;
  }

  @Override
  public Z next() {
    ++mN;
    for (long b = 1; b <= mN - mGap; ++b) {
      for (long a = 1; a <= b - mGap; ++a) {
        if (accepts(a, b, mN)) {
          mCount = mCount.add(1);
        }
      }
    }
    return mCount;
  }
}
