package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001818;
import irvine.oeis.a025.A025549;
import irvine.oeis.a275.A275286;

/**
 * A319150 a(n) = gcd(A275286(n), A001818(n+1)) / A025549(n+1)^2.
 * @author Gregory Morse
 */
public class A319150 extends LambdaSequence {

  /** Construct the sequence. */
  public A319150() {
    this(DirectSequence.forceCreate(0, new A001818()), DirectSequence.forceCreate(1, new A025549()), DirectSequence.create(new A275286()));
  }

  private A319150(final DirectSequence a001818, final DirectSequence a025549, final DirectSequence a275286) {
    super(0, n -> {
      final Q value = new Q(Functions.GCD.z(a275286.a(Z.valueOf(n)), a001818.a(Z.valueOf(n).add(1))),
        a025549.a(Z.valueOf(n).add(1)).square());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
