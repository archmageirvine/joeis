package irvine.oeis.a326;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A326650 Number of colored integer partitions using all colors of an n-set such that each block of part i with multiplicity j has a pattern of i*j distinct colors in increasing order.
 * @author Gregory Morse
 */
public class A326650 extends InverseBinomialTransformSequence {

  static Z column(final long n, final boolean weighted) {
    // At x=1 track both the block generating function and its derivative.
    Z count = Z.ONE;
    Z total = Z.ZERO;
    for (long i = 1; i <= n; ++i) {
      Z choices = Z.ONE;
      Z weight = Z.ZERO;
      for (long j = i; j <= n; j += i) {
        final Z b = Binomial.binomial(n, j);
        choices = choices.add(b);
        weight = weight.add(b.multiply(j));
      }
      total = total.multiply(choices).add(count.multiply(weight));
      count = count.multiply(choices);
    }
    return weighted ? total : count;
  }

  /** Construct the sequence. */
  public A326650() {
    super(0, new LambdaSequence(0, n -> column(n, false)), 0);
  }
}
