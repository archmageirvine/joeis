package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a356.A356867;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A365464 a(n) = n / gcd(n, A356867(n)).
 * @author Gregory Morse
 */
public class A365464 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A365464() {
    super(1, new A356867(), (n, v) -> {
      final Q value = new Q(n, Functions.GCD.z(Z.valueOf(n), v));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
