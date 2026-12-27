package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.a339.A339312;

/**
 * A324520 Number of integer partitions of n &gt; 0 where the minimum part equals the number of parts minus the number of distinct parts.
 * @author Gregory Morse
 */
public class A324520 extends A339312 {

  /** Construct the sequence. */
  public A324520() {
    super(1, Z.ZERO, (k, d) -> 1);
  }

  @Override
  protected void add(final int k, final int d, final Z[] row, final Z[] counts) {
    // The minimum part becomes the multiplicity of the largest part k.
    final long shift = (long) k * (k - d - 1);
    if (shift >= 0) {
      for (int n = k; n + shift < counts.length; ++n) {
        final int i = n + (int) shift;
        counts[i] = counts[i].add(n < 2 * k ? row[n] : row[n].subtract(row[n - k]));
      }
    }
  }
}
