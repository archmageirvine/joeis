package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340008 a(n) is the image of n under the map: n -&gt; n/2 if n is even, n-&gt; n^2 - 1 if n is an odd prime, otherwise n -&gt; n - 1.
 * @author Gregory Morse
 */
public class A340008 extends LambdaSequence {

  /** Construct the sequence. */
  public A340008() {
    super(1, n -> {
      final Q value = !Z.valueOf(n).mod(Z.valueOf(2)).isZero() ? new Q(Z.valueOf(n).isProbablePrime() ? Z.valueOf(n)
        .pow(2).subtract(1) : Z.valueOf(n).subtract(1)) : new Q(n, 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
