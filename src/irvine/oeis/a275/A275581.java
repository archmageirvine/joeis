package irvine.oeis.a275;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A275581 Numbers n such that A010846(n) &gt;= n/2.
 * @author Georg Fischer, Gregory Morse
 */
public class A275581 extends FiniteSequence {

  /** Construct the sequence. */
  public A275581() {
    super(1, FINITE, new Z[0]);
    // Summing sqrt(n/r) over all regular r bounds their count by
    // sqrt(n)*product(1-1/sqrt(p))^(-1), over primes p dividing n.
    // The product for the first five primes is < 40. For six primes
    // 2*product/sqrt(30030) < 1 and each further factor contributes
    // at most 1/(sqrt(p)-1) to the ratio.
    final int[] radical = new int[6400];
    Arrays.fill(radical, 1);
    for (int n = 1; n < radical.length; ++n) {
      if (n > 1 && radical[n] == 1) {
        for (int k = n; k < radical.length; k += n) {
          radical[k] *= n;
        }
      }
      int count = 0;
      for (int r = 1; r <= n; ++r) {
        if (n % radical[r] == 0) {
          ++count;
        }
      }
      if (2 * count >= n) {
        add(Z.valueOf(n));
      }
    }
  }
}
