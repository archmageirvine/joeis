package irvine.oeis.a304;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304328 a(n) = n/(largest perfect power divisor of n).
 * @author Gregory Morse
 */
public class A304328 extends LambdaSequence {

  /** Construct the sequence. */
  public A304328() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z best = Z.ONE;
      for (int k = 2; k <= Long.SIZE - Long.numberOfLeadingZeros(n); ++k) {
        Z power = Z.ONE;
        for (final Z p : fs.toZArray()) {
          power = power.multiply(p.pow(fs.getExponent(p) / k * k));
        }
        best = best.max(power);
      }
      return Z.valueOf(n).divide(best);
    });
  }
}
