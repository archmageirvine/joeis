package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A222810 Number of n-digit numbers N with distinct digits such that the reversal of N divides N.
 * @author Gregory Morse
 */
public class A222810 extends Sequence1 {

  private int mN = 0;

  protected boolean accept(final long n, final long reverse) {
    return n % reverse == 0;
  }

  private long count(final int remaining, final long n, final long reverse, final long place, final int used) {
    if (remaining == 0) {
      return accept(n, reverse) ? 1 : 0;
    }
    long total = 0;
    for (int d = n == 0 ? 1 : 0; d < 10; ++d) {
      if ((used & (1 << d)) == 0) {
        total += count(remaining - 1, 10 * n + d, reverse + place * d, 10 * place, used | (1 << d));
      }
    }
    return total;
  }

  @Override
  public Z next() {
    return mN >= 10 ? Z.ZERO : Z.valueOf(count(++mN, 0, 0, 1, 0));
  }
}
