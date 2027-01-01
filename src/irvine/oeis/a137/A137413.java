package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A137413 a(n) = the number of positive integers that are &lt;= n and are coprime to (the sum of the distinct prime divisors of n).
 * @author Gregory Morse
 */
public class A137413 extends LambdaSequence {

  /** Construct the sequence. */
  public A137413() {
    super(1, n -> {
      final long sum = Functions.SOPF.l(n);
      long count = 0;
      for (long k = 1; k <= n; ++k) {
        if (Functions.GCD.l(sum, k) == 1) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
