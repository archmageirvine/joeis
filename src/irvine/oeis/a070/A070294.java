package irvine.oeis.a070;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A070294 Smallest k such that k==i (mod(i!+1)) i=1,2,3,...,n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A070294 extends FiniteSequence {

  /** Construct the sequence. */
  public A070294() {
    super(1, FINITE, new Z[0]);
    int k = 0;
    int step = 1;
    int factorial = 1;
    for (int n = 1; ; ++n) {
      factorial *= n;
      final int modulus = factorial + 1;
      final int gcd = Functions.GCD.i(step, modulus);
      if ((n - k) % gcd != 0) {
        return;
      }
      while (k % modulus != n) {
        k += step;
      }
      add(Z.valueOf(k));
      step *= modulus / gcd;
    }
  }
}
