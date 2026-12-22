package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A398479 a(n) = (2*n)^n * binomial(3*n, n) / (n + 1). Central terms of A398477.
 * @author Gregory Morse
 */
public class A398479 extends LambdaSequence {

  /** Construct the sequence. */
  public A398479() {
    super(0, n -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(2).multiply(n).pow(n)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(3).multiply(n), Z.valueOf(n))), Z.valueOf(n).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
