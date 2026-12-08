package irvine.oeis.a215;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultinomialPowers;

/**
 * A215910 a(n) = sum of the n-th power of the multinomial coefficients in row n of triangle A036038.
 * @author Gregory Morse
 */
public class A215910 extends LambdaSequence {

  /** Construct the sequence. */
  public A215910() {
    super(0, n -> {
      final int size = Math.toIntExact(n);
      return new PartitionMultinomialPowers().value(size, size);
    });
  }
}
