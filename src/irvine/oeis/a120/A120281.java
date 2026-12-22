package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.oeis.LambdaSequence;

/**
 * A120281 Logarithmic numbers A002104[p+1] divided by p=Prime[n].
 * @author Gregory Morse
 */
public class A120281 extends LambdaSequence {

  /** Construct the sequence. */
  public A120281() {
    super(1, n -> {
      final Q value = Rationals.SINGLETON.sum(0, Functions.PRIME.z(n).longValueExact(), m -> Rationals.SINGLETON.sum(0, m,
        k -> new Q(Functions.FACTORIAL.z(m), Functions.FACTORIAL.z(k)))).divide(Functions.PRIME.z(n));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
