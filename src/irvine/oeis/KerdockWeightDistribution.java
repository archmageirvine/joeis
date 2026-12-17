package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Weight distributions of binary Kerdock codes and their formal duals.
 * @author Gregory Morse
 */
public class KerdockWeightDistribution extends FiniteSequence {

  /**
   * Construct the distribution for length 2^m.
   * @param m even number of variables
   * @param dual use the Preparata distribution
   */
  protected KerdockWeightDistribution(final int m, final boolean dual) {
    super(0, FINITE, new Z[0]);
    final int n = 1 << m;
    final int delta = 1 << (m / 2 - 1);
    // RM(1,m) contributes the two constant words and 2n-2 balanced words.
    // The remaining n/2-1 cosets split equally between the two bent weights.
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    counts[n] = Z.ONE;
    counts[n / 2] = Z.valueOf(2L * n - 2);
    counts[n / 2 - delta] = Z.valueOf((long) n * (n / 2 - 1));
    counts[n / 2 + delta] = counts[n / 2 - delta];
    final Z[] weights = dual ? BinaryBchWeightDistribution.macWilliams(counts, 2 * m) : counts;
    final int step = dual ? 2 : delta;
    for (int w = 0; w <= n; w += step) {
      add(weights[w]);
    }
  }
}
