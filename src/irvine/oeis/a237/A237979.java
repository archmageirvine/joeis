package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.a089.A089333;

/**
 * A237979 Number of strict partitions of n such that (least part) &gt; number of parts.
 * @author Gregory Morse
 */
public class A237979 extends A089333 {

  /** Construct the sequence. */
  public A237979() {
    super(1, k -> true);
  }

  @Override
  protected void accumulate(final Z[] counts, final Z[] row, final int k) {
    // Add a staircase and then k to each part.
    final long shift = k * (3L * k - 1) / 2;
    for (int n = k; n + shift < counts.length; ++n) {
      final int j = n + (int) shift;
      counts[j] = counts[j].add(row[n]);
    }
  }
}
