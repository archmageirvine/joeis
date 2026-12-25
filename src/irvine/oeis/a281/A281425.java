package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A281425 a(n) = [q^n] (1 - q)^n / Product_{j=1..n} (1 - q^j).
 * @author Gregory Morse
 */
public class A281425 extends LambdaSequence {

  /** Construct the sequence. */
  public A281425() {
    super(0, A281425::compute);
  }

  private static Z compute(final long n) {
    Z sum = Z.ZERO;
    Z binomial = Z.ONE;
    for (long j = 0; j <= n; ++j) {
      final Z term = binomial.multiply(Functions.PARTITIONS.z(n - j));
      sum = (j & 1) == 0 ? sum.add(term) : sum.subtract(term);
      binomial = binomial.multiply(n - j).divide(j + 1);
    }
    return sum;
  }
}
