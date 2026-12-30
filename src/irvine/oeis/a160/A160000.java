package irvine.oeis.a160;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A160000 Number of partitions of n into parts occurring in '3x+1'-trajectory starting with n.
 * @author Gregory Morse
 */
public class A160000 extends CollatzStatistic {

  protected A160000(final boolean distinct) {
    super(orbit -> {
      final int n = orbit.get(0).intValueExact();
      final Z[] counts = new Z[n + 1];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (final Z x : orbit) {
        if (x.compareTo(orbit.get(0)) <= 0) {
          final int d = x.intValueExact();
          for (int j = d; j <= n; ++j) {
            final int k = distinct ? n + d - j : j;
            counts[k] = counts[k].add(counts[k - d]);
          }
        }
      }
      return counts[n];
    });
  }

  /** Construct the sequence. */
  public A160000() {
    this(false);
  }
}
