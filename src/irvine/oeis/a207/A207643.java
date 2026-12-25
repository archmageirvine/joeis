package irvine.oeis.a207;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A207643 a(n) = 1 + (n-1) + (n-1)*[n/2-1] + (n-1)*[n/2-1]*[n/3-1] + (n-1)*[n/2-1]*[n/3-1]*[n/4-1] +... for n&gt;0 with a(0)=1, where [x] = floor(x).
 * @author Gregory Morse
 */
public class A207643 extends LambdaSequence {

  private static Z sum(final long n) {
    Z total = Z.ONE;
    Z product = Z.ONE;
    for (long k = 1; k <= n / 2; ++k) {
      product = product.multiply(n / k - 1);
      total = total.add(product);
    }
    return total;
  }

  /** Construct the sequence. */
  public A207643() {
    super(0, A207643::sum);
  }
}
