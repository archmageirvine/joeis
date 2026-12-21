package irvine.oeis.a280;

import irvine.math.q.Q;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280488 a(n) = n / A280489(n) = n / gcd(n,A241909(n)).
 * @author Gregory Morse
 */
public class A280488 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280488() {
    super(1, new A280489(), (n, v) -> {
      final Q value = new Q(n, v);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
