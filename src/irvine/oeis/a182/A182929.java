package irvine.oeis.a182;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A182929 The rows of the binomial triangle reduced to balanced ternary lists encoded as decimal numbers.
 * @author Gregory Morse
 */
public class A182929 extends LambdaSequence {

  /** Construct the sequence. */
  public A182929() {
    super(0, A182929::encode);
  }

  private static Z encode(final long n) {
    if (n <= 1) {
      return Z.valueOf(n);
    }
    Z res = Z.ZERO;
    for (long k = n - 1; k >= 0; --k) {
      final long r = Binomial.binomial(n - 1, k).mod(n);
      res = res.multiply(3);
      if (r == 1) {
        res = res.add(1);
      } else if (n > 2 && r == n - 1) {
        res = res.subtract(1);
      }
    }
    return res;
  }
}
