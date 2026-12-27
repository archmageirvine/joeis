package irvine.oeis.transform;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Counts of subsets of divisors with prescribed least common multiple.
 * @author Gregory Morse
 */
public final class LcmSubsetCounts {

  private LcmSubsetCounts() { }

  /**
   * Count nonempty subsets of divisors with least common multiple n.
   * @param n positive integer
   * @return subset count
   */
  public static Z lcmCount(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final int[] e = Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray();
    return count(e, 0, 1);
  }

  private static Z count(final int[] e, final int k, final int size) {
    if (k == e.length) {
      return Z.ONE.shiftLeft(size).subtract(1);
    }
    return count(e, k + 1, Math.multiplyExact(size, e[k] + 1))
      .subtract(count(e, k + 1, Math.multiplyExact(size, e[k])));
  }
}
