package irvine.math.group;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts isomorphism classes of groups of squarefree order by Holder's formula.
 * @author Gregory Morse
 */
public final class SquarefreeGroupCount {

  private SquarefreeGroupCount() { }

  /**
   * Return the number of groups with order the product of the given primes.
   * @param factors distinct prime factors
   * @return the number of isomorphism classes
   */
  public static Z count(final Z... factors) {
    final Z[] primes = factors.clone();
    Arrays.sort(primes);
    final int[][] opportunities = new int[primes.length][];
    final Z[][] weights = new Z[primes.length][];
    for (int j = 0; j < primes.length; ++j) {
      final int[] targets = new int[primes.length - j - 1];
      int size = 0;
      for (int k = j + 1; k < primes.length; ++k) {
        if (primes[k].mod(primes[j]).equals(Z.ONE)) {
          targets[size++] = k;
        }
      }
      opportunities[j] = Arrays.copyOf(targets, size);
      weights[j] = new Z[size + 1];
      weights[j][0] = Z.ZERO;
      for (int k = 1; k < weights[j].length; ++k) {
        weights[j][k] = weights[j][k - 1].multiply(primes[j]).add(1);
      }
    }
    return count(primes.length - 1, new boolean[primes.length], opportunities, weights);
  }

  private static Z count(final int n, final boolean[] divisor, final int[][] opportunities, final Z[][] weights) {
    if (n < 0) {
      return Z.ONE;
    }
    divisor[n] = true;
    final Z included = count(n - 1, divisor, opportunities, weights);
    divisor[n] = false;
    int actions = 0;
    for (final int target : opportunities[n]) {
      if (divisor[target]) {
        ++actions;
      }
    }
    // A prime not in the divisor contributes zero if it acts on no included prime.
    return actions == 0 ? included : included.add(weights[n][actions].multiply(count(n - 1, divisor, opportunities, weights)));
  }
}
