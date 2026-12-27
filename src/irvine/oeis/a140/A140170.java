package irvine.oeis.a140;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A140170 Numbers n such that n=s^pi(d_1)+s^pi(d_2)+...+s^pi(d_k) where s is sum of its digits and d_1d_2...d_k is the decimal expansion of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A140170 extends FiniteSequence {

  private static void search(final TreeSet<Z> solutions, final int left, final int min, final int sum, final int[] counts) {
    if (left == 0) {
      int n = 0;
      for (int d = 0; d < counts.length; ++d) {
        if (counts[d] > 0) {
          n += counts[d] * Z.valueOf(sum).pow(Functions.PRIME_PI.i(d)).intValueExact();
        }
      }
      final int[] digits = new int[10];
      for (int t = n; t > 0; t /= 10) {
        ++digits[t % 10];
      }
      if (Arrays.equals(counts, digits)) {
        solutions.add(Z.valueOf(n));
      }
    } else {
      for (int d = min; d < counts.length; ++d) {
        ++counts[d];
        search(solutions, left - 1, d, sum + d, counts);
        --counts[d];
      }
    }
  }

  /** Construct the sequence. */
  public A140170() {
    super(1, FINITE, new Z[0]);
    // For k digits, n <= k * (9k)^4, impossible for k >= 10.
    final TreeSet<Z> solutions = new TreeSet<>();
    for (int k = 1; k <= 9; ++k) {
      search(solutions, k, 0, 0, new int[10]);
    }
    for (final Z n : solutions) {
      add(n);
    }
  }
}
