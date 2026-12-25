package irvine.oeis.a261;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A261134 Number of partitions of subsets s of {1,...,n}, where all integers belonging to a run of consecutive members of s are required to be in different parts.
 * @author Gregory Morse
 */
public class A261134 extends Sequence0 {

  private Z[][] mCounts = {{Z.ONE}};

  @Override
  public Z next() {
    Z total = Z.ZERO;
    final int size = mCounts.length + 1;
    final Z[][] next = new Z[size][size];
    for (final Z[] row : next) {
      Arrays.fill(row, Z.ZERO);
    }
    for (int k = 0; k < mCounts.length; ++k) {
      for (int r = 0; r <= k; ++r) {
        final Z value = mCounts[k][r];
        total = total.add(value);
        next[k][0] = next[k][0].add(value);
        if (k > r) {
          next[k][r + 1] = next[k][r + 1].add(value.multiply(k - r));
        }
        next[k + 1][r + 1] = next[k + 1][r + 1].add(value);
      }
    }
    mCounts = next;
    return total;
  }
}
