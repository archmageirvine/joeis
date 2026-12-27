package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A065794 Numbers k such that the sum of all possible subsequences of the digits in k, excluding k itself, is k.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A065794 extends FiniteSequence {

  private void search(final int[] weights, final int k, final int n, final int sum) {
    if (k == weights.length) {
      if (sum == 0) {
        add(Z.valueOf(n));
      }
      return;
    }
    for (int d = k == 0 ? 1 : 0; d < 10; ++d) {
      final int t = sum + d * weights[k];
      if (t <= 0) {
        search(weights, k + 1, 10 * n + d, t);
      }
    }
  }

  /** Construct the sequence. */
  public A065794() {
    super(1, FINITE, new Z[0]);
    // Position i in an m-digit number contributes with weight 2^i*11^(m-i-1)
    // to the sum over all subsequences: arbitrary earlier digits, and a
    // multiplier 1 or 10 for each later digit. Subtract the number twice.
    // For m >= 9 all the resulting weights are positive.
    for (int m = 2; m <= 8; ++m) {
      final int[] weights = new int[m];
      int power = 1;
      int place = 1;
      for (int i = m - 1; i >= 0; --i) {
        weights[i] = (power << i) - 2 * place;
        power *= 11;
        place *= 10;
      }
      search(weights, 0, 0, 0);
    }
  }
}
