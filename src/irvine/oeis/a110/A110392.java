package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110392 a(n) = L((2n+1)^2)/L(2n+1), where L(n) = Lucas Number.
 * @author Gregory Morse
 */
public class A110392 extends LambdaSequence {

  /** Construct the sequence. */
  public A110392() {
    super(0, n -> {
      final Q value = new Q(Functions.FIBONACCI.z(Z.valueOf(2).multiply(n).add(1).pow(2).add(1)).multiply(2)
        .subtract(Functions.FIBONACCI.z(Z.valueOf(2).multiply(n).add(1).pow(2))),
        Functions.FIBONACCI.z(Z.valueOf(2).multiply(n).add(2)).multiply(2)
        .subtract(Functions.FIBONACCI.z(Z.valueOf(2).multiply(n).add(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
