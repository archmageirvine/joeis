package irvine.oeis.a131;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A131364 Number of partitions of n into distinct repdigits of digits of n.
 * @author Gregory Morse
 */
public class A131364 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final String digits = String.valueOf(++mN);
    final Z[] counts = new Z[mN + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int d = 1; d <= 9; ++d) {
      if (digits.indexOf('0' + d) >= 0) {
        for (long k = d; k <= mN; k = 10 * k + d) {
          for (int j = mN; j >= k; --j) {
            counts[j] = counts[j].add(counts[j - (int) k]);
          }
        }
      }
    }
    return counts[mN];
  }
}
