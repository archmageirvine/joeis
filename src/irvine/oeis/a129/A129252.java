package irvine.oeis.a129;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129252 Smallest prime factor p of n such that p^p is a divisor of n, a(n)=1 if no such factor exists.
 * @author Gregory Morse
 */
public class A129252 extends LambdaSequence {

  /** Construct the sequence. */
  public A129252() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        if (p.longValue() <= fs.getExponent(p)) {
          return p;
        }
      }
      return Z.ONE;
    });
  }
}
