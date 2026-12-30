package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a213.A213714;

/**
 * A257265 Distance to n from a leaf nearest to n in the binary beanstalk.
 * @author Gregory Morse
 */
public class A257265 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    // Descendants at a given depth form an interval. Search whole levels
    // so that a branch on the infinite trunk cannot trap the search.
    ++mN;
    long lo = Math.max(1, mN);
    long hi = lo;
    int depth = mN == 0 ? 1 : 0;
    while (true) {
      for (long k = lo; k <= hi; ++k) {
        if (A213714.inverse(k) == 0) {
          return Z.valueOf(depth);
        }
      }
      hi = 2 * A213714.inverse(hi) + 1;
      lo = 2 * A213714.inverse(lo);
      ++depth;
    }
  }
}
