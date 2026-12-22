package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292770 If sigma(n)+phi(n) is even then a(n) = (sigma(n)+phi(n))/2 otherwise -1.
 * @author Gregory Morse
 */
public class A292770 extends LambdaSequence {

  /** Construct the sequence. */
  public A292770() {
    super(1, n -> {
      final Q value = Functions.SIGMA.z(1, Z.valueOf(n))
        .add(Functions.PHI.z(Z.valueOf(n))).isEven() ? new Q(Functions.SIGMA.z(1, Z.valueOf(n))
        .add(Functions.PHI.z(Z.valueOf(n))), 2) : new Q(Z.valueOf(-1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
