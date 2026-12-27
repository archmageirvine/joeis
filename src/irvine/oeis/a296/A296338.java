package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A296338 a(n) = number of partitions of n into consecutive positive squares.
 * @author Gregory Morse
 */
public class A296338 extends Sequence1 {

  private long mN = 0;

  /**
   * Combine the contribution of a representation with the current result.
   * @param count current result
   * @param length number of squares
   * @return updated result
   */
  protected long update(final long count, final long length) {
    return count + 1;
  }

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    long first = 1;
    long sum = 0;
    for (long last = 1; last <= mN / last; ++last) {
      sum += last * last;
      while (sum > mN) {
        sum -= first * first;
        ++first;
      }
      if (sum == mN) {
        count = update(count, last - first + 1);
      }
    }
    return Z.valueOf(count);
  }
}
