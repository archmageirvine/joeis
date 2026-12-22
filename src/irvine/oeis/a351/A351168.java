package irvine.oeis.a351;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006530;
import irvine.oeis.a071.A071178;

/**
 * A351168 If n = p_1^e_1 * ... * p_k^e_k, where p_1 &lt; ... &lt; p_k are primes, then a(n) is obtained by replacing the last factor p_k^e_k by (p_k - 1)^e_k; a(1) = 1.
 * @author Gregory Morse
 */
public class A351168 extends LambdaSequence {

  /** Construct the sequence. */
  public A351168() {
    this(DirectSequence.create(new A006530()), DirectSequence.create(new A071178()));
  }

  private A351168(final DirectSequence a006530, final DirectSequence a071178) {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n)).multiply(new Q(Z.valueOf(1)).subtract(new Q(1, a006530.a(Z.valueOf(n))))
        .pow(a071178.a(Z.valueOf(n)).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
