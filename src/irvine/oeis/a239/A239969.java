package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A239969 Least positive k such that triangular(n) + triangular(n+k) is a triangular number (A000217), or -1 if no such k exists.
 * @author Gregory Morse
 */
public class A239969 extends AbstractSequence {

  private long mN = 2;

  /** Construct the sequence. */
  public A239969() {
    super(3);
  }

  @Override
  public Z next() {
    final long n = ++mN;
    final long h = n * (n + 1);
    // Let t = n+k. The two factors are m-t and m+t+1.
    for (long a = n; a > 0; --a) {
      if (h % a == 0) {
        final long difference = h / a - a;
        if ((difference & 1) == 1 && difference > 2 * n + 1) {
          return Z.valueOf((difference - 1) / 2 - n);
        }
      }
    }
    return Z.NEG_ONE;
  }
}
