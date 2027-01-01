package irvine.oeis.a131;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A131361 Number of partitions of n into repdigits of digits of n.
 * @author Gregory Morse
 */
public class A131361 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    int mask = 0;
    for (int n = ++mN; n > 0; n /= 10) {
      mask |= 1 << (n % 10);
    }
    final Z[] counts = new Z[mN + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int d = 1; d <= 9; ++d) {
      if ((mask & (1 << d)) != 0) {
        for (long p = d; p <= mN; p = 10 * p + d) {
          for (int n = (int) p; n <= mN; ++n) {
            counts[n] = counts[n].add(counts[n - (int) p]);
          }
        }
      }
    }
    return counts[mN];
  }
}
