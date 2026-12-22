package irvine.oeis.a289;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A289830 a(n) satisfies the equation n/(n-1) + a(n)/n! = H(n), where H(n) is the n-th harmonic number.
 * @author Gregory Morse
 */
public class A289830 extends LambdaSequence {

  /** Construct the sequence. */
  public A289830() {
    super(2, n -> {
      final Q value = new Q(Functions.FACTORIAL.z(n)).multiply(Functions.HARMONIC.q(n).subtract(new Q(n, Z.valueOf(n)
        .subtract(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
