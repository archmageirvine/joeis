package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A193585 Number of cycles under iteration of sum of squares of digits in base b.
 * @author Gregory Morse
 */
public class A193585 extends AbstractSequence {
  private final boolean mPoints;
  private int mBase = 1;

  /** Construct the sequence. */
  public A193585() {
    this(false);
  }

  /**
   * Choose a count of nontrivial cycles or of all periodic points.
   * @param points whether to count points rather than cycles
   */
  protected A193585(final boolean points) {
    super(2);
    mPoints = points;
  }

  private int digitSquares(int n) {
    int sum = 0;
    while (n > 0) {
      final int d = n % mBase;
      sum += d * d;
      n /= mBase;
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mBase;
    // Every value at least b^2 strictly decreases; the image of
    // a smaller positive value is at most 2(b-1)^2.
    final int bound = Math.max(Math.multiplyExact(mBase, mBase) - 1,
      Math.multiplyExact(2, Math.multiplyExact(mBase - 1, mBase - 1)));
    final int[] seen = new int[bound + 1];
    final int[] depths = new int[bound + 1];
    long count = 0;
    for (int i = 1; i <= bound; ++i) {
      int k = i;
      int depth = 0;
      while (seen[k] == 0) {
        seen[k] = i;
        depths[k] = depth++;
        k = digitSquares(k);
      }
      if (seen[k] == i) {
        final int length = depth - depths[k];
        count += mPoints ? length : length == 1 ? 0 : 1;
      }
    }
    return Z.valueOf(count);
  }
}
