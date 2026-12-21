package irvine.oeis.a382;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A382877 Number of ways to permute the prime indices of n so that the run-sums are all equal.
 * @author Gregory Morse
 */
public class A382877 extends HeinzWords {

  /**
   * Count permutations with constant run sum.
   * @param parts sorted prime indices
   * @return number of permutations
   */
  public static Z count(final int[] parts) {
    if (parts.length == 0) {
      return Z.ONE;
    }
    final int[] totals = CompositionParts.runSums(parts);
    final int[] indices = CompositionParts.runLeaders(parts, CompositionParts.RunType.EQUAL);
    final int[] runs = new int[indices.length];
    Z result = Z.ZERO;
    // The common sum must be an integral multiple of each index and
    // divide each letter's total. Adjacent runs must have different letters.
    outer:
    for (final Z s : Jaguar.factor(totals[0]).divisors()) {
      final int sum = s.intValueExact();
      for (int k = 0; k < indices.length; ++k) {
        if (sum % indices[k] != 0 || totals[k] % sum != 0) {
          continue outer;
        }
        runs[k] = totals[k] / sum;
      }
      result = result.add(separated(runs));
    }
    return result;
  }

  /** Construct the sequence. */
  public A382877() {
    super(A382877::count);
  }
}
