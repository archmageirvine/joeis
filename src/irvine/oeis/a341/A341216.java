package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A341216 Triangle read by columns T(n,k) k &gt; n &gt;= 1: Last survivor positions in a modified Josephus problem for n numbers, where after each deletion the counting starts over at the lowest existing number n, rather than continuing from the current position.
 * @author Gregory Morse
 */
public class A341216 extends Triangle {

  /** Construct the sequence. */
  public A341216() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final int step = n + 2;
    int r = 1;
    for (int size = 2; size <= k + 1; ++size) {
      final int victim = step % size;
      if (victim != 0 && victim <= r) {
        ++r;
      }
    }
    return Z.valueOf(r);
  }
}
