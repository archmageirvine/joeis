package irvine.oeis.a379;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379108 Dirichlet convolution of sigma with A359579.
 * @author Gregory Morse
 */
public class A379108 extends LambdaSequence {

  private static Z coefficient(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z product = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      final Z value;
      if (Z.TWO.equals(p)) {
        value = p.pow(e);
      } else if (p.add(1).bitCount() == 1) {
        value = p.pow(e + 2).subtract(p.pow(e & 1)).divide(p.square().subtract(1));
      } else {
        value = p.pow(e + 1).subtract(1).divide(p.subtract(1));
      }
      product = product.multiply(value);
    }
    return product;
  }

  /** Construct the sequence. */
  public A379108() {
    super(1, A379108::coefficient);
  }
}
