package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A231812 Number of endofunctions on [n] where all nonempty preimages have the same cardinality.
 * @author Gregory Morse
 */
public class A231812 extends LambdaSequence {

  private static Z count(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z factorial = Functions.FACTORIAL.z(n);
    Z sum = Z.ZERO;
    for (long d = 1; d <= n; ++d) {
      if (n % d == 0) {
        sum = sum.add(Binomial.binomial(n, d).multiply(factorial).divide(Functions.FACTORIAL.z(n / d).pow(d)));
      }
    }
    return sum;
  }

  /** Construct the sequence. */
  public A231812() {
    super(0, A231812::count);
  }
}
