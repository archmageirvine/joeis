package irvine.oeis.a345;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A345044 If n = Product p(k)^e(k) then a(n) = LCM (p(k)^e(k) - 1).
 * @author Gregory Morse
 */
public class A345044 extends LambdaSequence {

  /** Construct the sequence. */
  public A345044() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z lcm = Z.ONE;
      for (final Z p : fs.toZArray()) {
        lcm = lcm.lcm(p.pow(fs.getExponent(p)).subtract(1));
      }
      return lcm;
    });
  }
}
