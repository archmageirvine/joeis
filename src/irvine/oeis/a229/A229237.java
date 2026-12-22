package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A229237 E.g.f. A(x) satisfies: A(x)^A(x) = 1/(1 - x*A(x)^4).
 * @author Gregory Morse
 */
public class A229237 extends LambdaSequence {

  /** Construct the sequence. */
  public A229237() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, k -> new Q(Z.valueOf(4).multiply(n).subtract(k).add(1))
        .pow(Z.valueOf(k).subtract(1).longValueExact()).multiply(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)))
        .multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
