package irvine.oeis.a156;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A156144 Number of partitions of n into parts having in decimal representation the same digital root as n has.
 * @author Gregory Morse
 */
public class A156144 extends LambdaSequence {

  /** Construct the sequence. */
  public A156144() {
    super(1, n -> {
      final int m = Math.toIntExact(n);
      final Z[] counts = new Z[m + 1];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (int k = m; k > 0; k -= 9) {
        for (int j = k; j <= m; ++j) {
          counts[j] = counts[j].add(counts[j - k]);
        }
      }
      return counts[m];
    });
  }
}
