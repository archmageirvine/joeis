package irvine.oeis.a057;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A057562 Number of partitions of n into parts all relatively prime to n.
 * @author Sean A. Irvine
 */
public class A057562 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Z[] counts = new Z[mN + 1];
    Arrays.fill(counts, Z.ONE); // Ones are always allowed.
    for (int k = 2; k <= mN; ++k) {
      if (Functions.GCD.i(k, mN) == 1) {
        for (int j = k; j <= mN; ++j) {
          counts[j] = counts[j].add(counts[j - k]);
        }
      }
    }
    return counts[mN];
  }
}
