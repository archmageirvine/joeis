package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346788 Product over all partitions lambda of n of the product of distinct parts in lambda.
 * @author Gregory Morse
 */
public class A346788 extends LambdaSequence {

  /** Construct the sequence. */
  public A346788() {
    super(0, n -> {
      Z product = Z.ONE;
      for (long k = 2; k <= n; ++k) {
        product = product.multiply(Z.valueOf(k).pow(Functions.PARTITIONS.z(n - k).intValueExact()));
      }
      return product;
    });
  }
}
