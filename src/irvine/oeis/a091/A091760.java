package irvine.oeis.a091;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091760 a(n) = 0^n + 3*((n+2)^n/(n+3) - (-1)^n/(n+3)).
 * @author Gregory Morse
 */
public class A091760 extends LambdaSequence {

  /** Construct the sequence. */
  public A091760() {
    super(0, n -> {
      final Q value = new Q(Z.valueOf(0).pow(n)).add(new Q(Z.valueOf(3)).multiply(new Q(Z.valueOf(n).add(2).pow(n),
        Z.valueOf(n).add(3)).subtract(new Q(Z.valueOf(-1).pow(n), Z.valueOf(n).add(3)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
