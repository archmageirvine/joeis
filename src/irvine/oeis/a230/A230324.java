package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230324 a(n) = A226158(n) - 2*A226158(n+1).
 * @author Gregory Morse
 */
public class A230324 extends LambdaSequence {

  private static Z coefficient(final long n) {
    if (n == 1) {
      return Z.NEG_ONE;
    }
    if (n == 0 || (n & 1) != 0) {
      return Z.ZERO;
    }
    // The source e.g.f. is -x*(1+tanh(x/2)).
    final Q value = Functions.BERNOULLI.q(n).multiply(Z.ONE.subtract(Z.ONE.shiftLeft(n)).multiply2());
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral coefficient");
    }
    return value.num();
  }

  /** Construct the sequence. */
  public A230324() {
    super(0, n -> coefficient(n).subtract(coefficient(n + 1).multiply2()));
  }
}
