package irvine.oeis.a400;

import java.util.Arrays;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400513 Number of cycles (including fixed points) of the 4-digit Kaprekar map in base n.
 * @author Sean A. Irvine
 */
public class A400513 extends Sequence1 {

  // After Rustem Galyavin

  private int mBase = 1;

  private static long kaprekar(final long x, final int b) {
    final int[] d = {
      (int) (x / ((long) b * b * b) % b),
      (int) (x / ((long) b * b) % b),
      (int) (x / b % b),
      (int) (x % b)
    };
    Arrays.sort(d);
    final long lo = ((long) d[0] * b + d[1]) * b * b + (long) d[2] * b + d[3];
    final long hi = ((long) d[3] * b + d[2]) * b * b + (long) d[1] * b + d[0];
    return hi - lo;
  }

  @Override
  public Z next() {
    ++mBase;
    final long limit = (long) mBase * mBase * mBase * mBase;
    final HashSet<Long> seen = new HashSet<>();
    long count = 0;
    for (long x = 0; x < limit; ++x) {
      // Skip numbers with four identical digits.
      final int d0 = (int) (x / ((long) mBase * mBase * mBase) % mBase);
      final int d1 = (int) (x / ((long) mBase * mBase) % mBase);
      final int d2 = (int) (x / mBase % mBase);
      final int d3 = (int) (x % mBase);
      if (d0 == d1 && d1 == d2 && d2 == d3) {
        continue;
      }
      if (seen.contains(x)) {
        continue;
      }
      final HashSet<Long> path = new HashSet<>();
      long y = x;
      while (!path.contains(y) && !seen.contains(y)) {
        path.add(y);
        y = kaprekar(y, mBase);
      }
      if (path.contains(y) && y != 0) {
        ++count;
      }
      seen.addAll(path);
    }
    return Z.valueOf(count);
  }
}
