package irvine.oeis.a122;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122410 a(n) is the sum of j's for those k's, 1 &lt;= k &lt;= n, where gcd(k,n) = p^j, p = prime.
 * @author Gregory Morse
 */
public class A122410 extends LambdaSequence {

  /** Construct the sequence. */
  public A122410() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        long m = n;
        final long q = p.longValueExact();
        for (int j = 1; m % q == 0; ++j) {
          m /= q;
          sum = sum.add(Functions.PHI.z(m).multiply(j));
        }
      }
      return sum;
    });
  }
}
