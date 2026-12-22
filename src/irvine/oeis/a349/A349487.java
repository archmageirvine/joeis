package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A349487 a(n) = A132739((n-5)*(n+5)).
 * @author Gregory Morse
 */
public class A349487 extends LambdaSequence {

  /** Construct the sequence. */
  public A349487() {
    super(6, n -> {
      final Q value = new Q(Z.valueOf(n).subtract(5).multiply(Z.valueOf(n).add(5)), Z.valueOf(5)
        .pow(Functions.VALUATION.z(Z.valueOf(n).subtract(5).multiply(Z.valueOf(n).add(5)),
        Z.valueOf(5))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
