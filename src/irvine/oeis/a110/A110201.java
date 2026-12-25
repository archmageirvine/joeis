package irvine.oeis.a110;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110201 a(n) = sum of squares of numbers &lt; 2^n having exactly [n/2]+1 ones in their binary expansion.
 * @author Gregory Morse
 */
public class A110201 extends LambdaSequence {

  /** Construct the sequence. */
  public A110201() {
    super(1, A110201::compute);
  }

  private static Z compute(final long n) {
    if (n <= 1) {
      return Z.ONE;
    }
    final long k = n / 2;
    final Z p = Z.TWO.pow(n);
    return p.square().subtract(1).divide(3).multiply(Binomial.binomial(n - 2, k))
      .add(p.subtract(1).square().multiply(Binomial.binomial(n - 2, k - 1)));
  }
}
