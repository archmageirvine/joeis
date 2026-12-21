package irvine.oeis.a301;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a086.A086781;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A301705 a(n) is the number of zero coefficients of the polynomial (x-1)*(x^2-1)*...*(x^n-1) below the leading coefficient.
 * @author Gregory Morse
 */
public class A301705 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A301705() {
    super(1, new A086781().skip(1), (n, v) -> {
      final Q value = new Q(Z.valueOf(1)).add(new Q(Z.valueOf(n).add(1).multiply(n), 2)).subtract(v);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
