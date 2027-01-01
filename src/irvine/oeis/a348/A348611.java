package irvine.oeis.a348;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348611 Number of ordered factorizations of n with no adjacent equal factors.
 * @author Gregory Morse
 */
public class A348611 extends LambdaSequence {

  private static Z count(final long n, final long last) {
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final long k = d.longValueExact();
      if (k > 1 && k != last) {
        sum = sum.add(count(n / k, k));
      }
    }
    return sum;
  }

  /** Construct the sequence. */
  public A348611() {
    super(1, n -> count(n, 0));
  }
}
