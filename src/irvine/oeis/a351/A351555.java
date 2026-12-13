package irvine.oeis.a351;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a003.A003961;

/**
 * A351555 a(n) is the number of odd prime factors of sigma(n) that do not divide A003961(n) and the valuation(n, p) is different from valuation(sigma(n), p).
 * @author Gregory Morse
 */
public class A351555 extends LambdaSequence {

  private static final A003961 SHIFT = new A003961();

  static int violations(final Z n) {
    final Z shifted = SHIFT.a(n);
    final FactorSequence fs = Jaguar.factor(Functions.SIGMA1.z(n));
    int count = 0;
    for (final Z p : fs.toZArray()) {
      if (p.isOdd() && !shifted.mod(p).isZero() && fs.getExponent(p) != Functions.VALUATION.i(n, p)) {
        ++count;
      }
    }
    return count;
  }

  /** Construct the sequence. */
  public A351555() {
    super(1, n -> Z.valueOf(violations(Z.valueOf(n))));
  }
}
