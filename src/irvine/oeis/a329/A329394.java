package irvine.oeis.a329;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionLyndonCounts;
import irvine.oeis.Sequence1;

/**
 * A329394 Number of compositions of n whose Lyndon and co-Lyndon factorizations both have the same length.
 * @author Gregory Morse
 */
public class A329394 extends Sequence1 {

  private int mN = 0;

  private long count(final int[] parts, final int pos, final int remaining) {
    if (remaining == 0) {
      final int[] word = Arrays.copyOf(parts, pos);
      return CompositionLyndonCounts.length(word, false) == CompositionLyndonCounts.length(word, true) ? 1 : 0;
    }
    long sum = 0;
    for (int k = 1; k <= remaining; ++k) {
      parts[pos] = k;
      sum += count(parts, pos + 1, remaining - k);
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf(count(new int[mN], 0, mN));
  }
}
