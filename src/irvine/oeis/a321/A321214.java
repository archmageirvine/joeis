package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a014.A014448;
import irvine.oeis.a064.A064535;

/**
 * A321214 a(n) = ((2 + sqrt(5))^p + (2 - sqrt(5))^p - 2^(p+1))/p where p = prime(n).
 * @author Gregory Morse
 */
public class A321214 extends LambdaSequence {

  /** Construct the sequence. */
  public A321214() {
    this(DirectSequence.forceCreate(0, new A014448()), DirectSequence.forceCreate(0, new A064535()));
  }

  private A321214(final DirectSequence a014448, final DirectSequence a064535) {
    super(1, n -> {
      final Q value = new Q(a014448.a(Functions.PRIME.z(n)).subtract(4), Functions.PRIME.z(n))
        .subtract(a064535.a(Z.valueOf(n)).multiply(2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
