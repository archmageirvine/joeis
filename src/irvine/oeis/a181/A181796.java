package irvine.oeis.a181;

import java.util.Arrays;

import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.transform.FactorizationStatistic;

/**
 * A181796 a(n) = number of divisors of n whose canonical prime factorizations contain no repeated positive exponents (cf. A130091).
 * @author Gregory Morse
 */
public class A181796 extends FactorizationStatistic {

  /** Construct the sequence. */
  public A181796() {
    super(false, A181796::count);
  }

  /**
   * Count divisors with pairwise distinct positive exponents.
   * @param fs prime factorization
   * @return count including 1
   */
  public static Z count(final FactorSequence fs) {
    final int[] caps = Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).sorted().toArray();
    final Z[] counts = new Z[caps.length + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    int max = 0;
    for (final int cap : caps) {
      // All j previously assigned positive exponents are at most cap.
      max = Math.min(max + 1, cap);
      for (int j = max; j > 0; --j) {
        counts[j] = counts[j].add(counts[j - 1].multiply(cap - j + 1));
      }
    }
    return Arrays.stream(counts).reduce(Z.ZERO, Z::add);
  }
}
