package irvine.oeis.a232;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A232541 Multiplicative Smith numbers: Composite numbers n such that the product of nonzero digits of n = product of nonzero digits of prime factors of n.
 * @author Gregory Morse
 */
public class A232541 extends FilterSequence {

  /** Construct the sequence. */
  public A232541() {
    super(1, new A002808(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z product = Z.ONE;
      for (final Z p : fs.toZArray()) {
        product = product.multiply(Functions.DIGIT_NZ_PRODUCT.z(p).pow(fs.getExponent(p)));
      }
      return product.equals(Functions.DIGIT_NZ_PRODUCT.z(n));
    });
  }
}
