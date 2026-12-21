package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381681 a(n) is one of two integer components (with A000254) used in computing the inverse second moment of X+n, where X~Poisson(1).
 * @author Gregory Morse
 */
public class A381681 extends LambdaSequence {

  /** Construct the sequence. */
  public A381681() {
    super(0, n -> {
      final Q value = new Q(Functions.FACTORIAL.z(n)).multiply(Rationals.SINGLETON.sum(1, n, i -> new Q(1, i)
        .multiply(Rationals.SINGLETON.sum(0, Z.valueOf(i).subtract(1).longValueExact(),
        j -> new Q(Z.valueOf(-1).pow(j), Functions.FACTORIAL.z(j))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
