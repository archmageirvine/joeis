package irvine.oeis.a293;

import irvine.math.q.Q;
import irvine.oeis.a096.A096012;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293621 Numbers k such that (2*k)^2 + 1 and (2*k+2)^2 + 1 are both primes.
 * @author Gregory Morse
 */
public class A293621 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A293621() {
    super(1, new A096012(), v -> {
      final Q value = new Q(v, 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
