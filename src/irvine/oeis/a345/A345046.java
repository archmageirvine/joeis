package irvine.oeis.a345;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A345046 If n = Product p(k)^e(k) then a(n) = LCM (p(k)-1)^e(k).
 * @author Gregory Morse
 */
public class A345046 extends LambdaSequence {

  /** Construct the sequence. */
  public A345046() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z lcm = Z.ONE;
      for (final Z p : fs.toZArray()) {
        lcm = lcm.lcm(p.subtract(1).pow(fs.getExponent(p)));
      }
      return lcm;
    });
  }
}
