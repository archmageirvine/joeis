package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402385 Number of connected loop-graphical partitions of 2n.
 * @author Sean A. Irvine
 */
public class A402385 extends Sequence0 {

  private int mN = -1;

  private boolean loopGraphical(final int[] d, final int len) {
    int sum = 0;
    for (int j = 1; j <= len; ++j) {
      sum += d[j - 1];
      int rhs = j * (j + 1);
      for (int k = j; k < len; ++k) {
        rhs += Math.min(d[k], j);
      }
      if (sum > rhs) {
        return false;
      }
    }
    return true;
  }

  private long count(final int[] d, final int pos, final int remaining, final int top) {
    if (remaining == 0) {
      if (pos == 2 && d[0] == 2 && d[1] == 2) {
        return 0;
      }
      return loopGraphical(d, pos) ? 1 : 0;
    }
    if (pos >= d.length) {
      return 0;
    }
    long total = 0;
    final int min = (remaining - 1) / (d.length - pos);
    for (int p = Math.min(remaining, top); p > min; --p) {
      d[pos] = p;
      total += count(d, pos + 1, remaining - p, p);
    }
    return total;
  }

  @Override
  public Z next() {
    ++mN;
    final int[] d = new int[mN + 1];
    return Z.valueOf(count(d, 0, 2 * mN, 2 * mN));
  }
}
