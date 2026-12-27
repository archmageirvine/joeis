package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A119616 Second elementary symmetric function of divisors of n.
 * @author Gregory Morse
 */
public class A119616 extends LambdaSequence {

  /** Construct the sequence. */
  public A119616() {
    super(1, n -> {
      final Q value = new Q(Functions.SIGMA1.z(Z.valueOf(n)).square().subtract(Functions.SIGMA.z(2, Z.valueOf(n))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
