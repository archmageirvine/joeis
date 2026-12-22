package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A235600 a(n) = n/d(n) if d(n) divides n, otherwise a(n) = n, where d(n) is the sum of the digits of n (A007953).
 * @author Gregory Morse
 */
public class A235600 extends LambdaSequence {

  /** Construct the sequence. */
  public A235600() {
    super(1, n -> {
      final Z s = Functions.DIGIT_SUM.z(10, Z.valueOf(n));
      final Q value = !Z.valueOf(n).mod(s).isZero() ? new Q(Z.valueOf(n)) : new Q(n, s);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
