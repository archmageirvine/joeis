package irvine.oeis.a351;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351539 Number of odd prime factors p of n such that p^(1+valuation(n,p)) divides sigma(n).
 * @author Gregory Morse
 */
public class A351539 extends LambdaSequence {

  static int count(final Z n) {
    final Z sigma = Functions.SIGMA1.z(n);
    final FactorSequence fs = Jaguar.factor(n);
    int count = 0;
    for (final Z p : fs.toZArray()) {
      if (p.isOdd() && Functions.VALUATION.i(sigma, p) > fs.getExponent(p)) {
        ++count;
      }
    }
    return count;
  }

  /** Construct the sequence. */
  public A351539() {
    super(1, n -> Z.valueOf(count(Z.valueOf(n))));
  }
}
