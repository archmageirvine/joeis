package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340801 a(n) is the image of n under the map f defined as f(n) = n^2 - 2 if n is an odd prime, f(n) = n/2 if n is even, and f(n) = n - 1 otherwise.
 * @author Gregory Morse
 */
public class A340801 extends LambdaSequence {

  /** Construct the sequence. */
  public A340801() {
    super(1, n -> {
      final Q value = !Z.valueOf(n).mod(Z.valueOf(2)).isZero() ? new Q(Z.valueOf(n).isProbablePrime() ? Z.valueOf(n)
        .pow(2).subtract(2) : Z.valueOf(n).subtract(1)) : new Q(n, 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
