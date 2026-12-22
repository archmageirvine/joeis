package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129587 a(n) = n!*((1 + 3n + n^2)*H(n) - n), where H(n) is the n-th harmonic number.
 * @author Gregory Morse
 */
public class A129587 extends LambdaSequence {

  /** Construct the sequence. */
  public A129587() {
    super(1, n -> {
      final Q value = new Q(Functions.FACTORIAL.z(n)).multiply(new Q(Z.valueOf(3).multiply(n).add(1).add(Z.valueOf(n)
        .pow(2))).multiply(Functions.HARMONIC.q(n)).subtract(n));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
