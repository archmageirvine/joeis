package irvine.oeis.a319;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319708 Product of A276086(d) over proper divisors d of n.
 * @author Gregory Morse
 */
public class A319708 extends LambdaSequence {

  /** Construct the sequence. */
  public A319708() {
    super(1, A319708::compute);
  }

  private static Z compute(final long n) {
    Z res = Z.ONE;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.equals(Z.valueOf(n))) {
        res = res.multiply(Functions.PRIMORIAL_BASE_EXP.z(d));
      }
    }
    return res;
  }
}
