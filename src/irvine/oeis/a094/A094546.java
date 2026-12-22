package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A094546 Number of n-member minimal T_0-covers.
 * @author Gregory Morse
 */
public class A094546 extends LambdaSequence {

  /** Construct the sequence. */
  public A094546() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(n, Z.ONE.shiftLeft(n).subtract(1).longValueExact(),
        m -> new Q(Functions.FACTORIAL.z(m), Functions.FACTORIAL.z(n))
        .multiply(Functions.BINOMIAL.z(Z.ONE.shiftLeft(n).subtract(n).subtract(1), Z.valueOf(m)
        .subtract(n))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
