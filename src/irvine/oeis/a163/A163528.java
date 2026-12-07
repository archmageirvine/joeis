package irvine.oeis.a163;

import java.util.ArrayList;
import java.util.Collections;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A163528 The X-coordinate of the n-th point in the Peano curve A163334.
 * @author Sean A. Irvine
 */
public class A163528 extends Sequence0 {

  private long mN = -1;

  protected Z select(final long x, final long y) {
    return Z.valueOf(y);
  }

  @Override
  public Z next() {
    final ArrayList<Long> d = new ArrayList<>();
    long n = ++mN;
    while (n != 0 || (d.size() & 1) == 1 || d.isEmpty()) {
      d.add(n % 3);
      n /= 3;
    }
    Collections.reverse(d);
    final ArrayList<Long> xs = new ArrayList<>();
    final ArrayList<Long> ys = new ArrayList<>();
    long sumY = 0;
    long sumX = 0;
    for (int i = 0; i < d.size(); i += 2) {
      final long a = d.get(i);
      final long b = d.get(i + 1);
      final long u = (sumY & 1) == 1 ? 2 - a : a;
      xs.add(u);
      sumX += u;
      final long v = (sumX & 1) == 1 ? 2 - b : b;
      sumY += v;
      ys.add(v);
    }
    long x = 0;
    long y = 0;
    for (final long v : xs) {
      x = 3 * x + v;
    }
    for (final long v : ys) {
      y = 3 * y + v;
    }
    return select(x, y);
  }
}
