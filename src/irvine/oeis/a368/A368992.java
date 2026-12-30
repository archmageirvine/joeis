package irvine.oeis.a368;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A368992 a(n) = A336546(A005940(1+n)).
 * @author Gregory Morse
 */
public class A368992 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A368992() {
    super(0, new A005940(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z product = Z.ONE;
      for (final Z p : fs.toZArray()) {
        final Z s = Functions.SIGMA1.z(p.pow(fs.getExponent(p)));
        if (!product.gcd(s).isOne()) {
          return Z.ZERO;
        }
        product = product.multiply(s);
      }
      return Z.ONE;
    });
  }
}
