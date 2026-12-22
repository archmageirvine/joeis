package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403756 a(n) = phi(2*n+1)/2^omega(2*n+1).
 * @author Gregory Morse
 */
public class A403756 extends LambdaSequence {

  /** Construct the sequence. */
  public A403756() {
    super(0, n -> {
      final Q value = new Q(Functions.PHI.z(Z.valueOf(2).multiply(n).add(1)), Z.valueOf(2)
        .pow(Functions.OMEGA.z(Z.valueOf(2).multiply(n).add(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
