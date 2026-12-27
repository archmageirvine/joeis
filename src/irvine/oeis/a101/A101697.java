package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A101697 Numbers n such that phi(n) is equal to d_1!+d_2!+...+d_k!, where d_1 d_2 ... d_k is the decimal expansion of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A101697 extends FiniteSequence {

  /** Construct the sequence. */
  public A101697() {
    super(1, FINITE, new Z[0]);
    final int[] factorial = new int[10];
    for (int d = 0; d < factorial.length; ++d) {
      factorial[d] = Functions.FACTORIAL.i(d);
    }
    // Below 10^16 the product of p/(p-1) over distinct prime factors
    // is < 8 by the primorial bound. Above that use phi(n) >= sqrt(n/2).
    // Thus at most 8 digits are possible, and n <= 8 * 8 * 9!.
    final int[] phi = new int[64 * factorial[9] + 1];
    for (int n = 1; n < phi.length; ++n) {
      phi[n] = n;
    }
    for (int n = 1; n < phi.length; ++n) {
      if (n > 1 && phi[n] == n) {
        for (int k = n; k < phi.length; k += n) {
          phi[k] -= phi[k] / n;
        }
      }
      int sum = 0;
      for (int m = n; m > 0; m /= 10) {
        sum += factorial[m % 10];
      }
      if (sum == phi[n]) {
        add(Z.valueOf(n));
      }
    }
  }
}
