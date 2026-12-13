package irvine.oeis.a119;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A119999 Number of partitions of n into parts that occur in decimal representation as substrings of n.
 * @author Gregory Morse
 */
public class A119999 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final String decimal = Integer.toString(++mN);
    final Set<Integer> parts = new HashSet<>();
    for (int i = 0; i < decimal.length(); ++i) {
      // A leading zero does not create a new positive part.
      if (decimal.charAt(i) != '0') {
        int part = 0;
        for (int j = i; j < decimal.length(); ++j) {
          part = 10 * part + decimal.charAt(j) - '0';
          parts.add(part);
        }
      }
    }
    final Z[] counts = new Z[mN + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (final int part : parts) {
      for (int k = part; k <= mN; ++k) {
        counts[k] = counts[k].add(counts[k - part]);
      }
    }
    return counts[mN];
  }
}
