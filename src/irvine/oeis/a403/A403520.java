package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403520 a(n) is the least number with the property that if x has maximum order modulo n and x' == x (mod a(n)), then x' also has maximum order modulo n.
 * @author Gregory Morse
 */
public class A403520 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403520() {
    super(1, new A403529(), A403520::period);
  }

  private static Z period(final Z modulus) {
    final FactorSequence fs = Jaguar.factor(modulus);
    Z product = Z.ONE;
    for (final Z p : fs.toZArray()) {
      product = product.multiply(p.pow(Math.min(fs.getExponent(p), p.equals(Z.TWO) ? 3 : 2)));
    }
    return product;
  }
}
