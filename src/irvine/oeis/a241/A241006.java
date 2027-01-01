package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a240.A240979;

/**
 * A241006 Number of positive numbers &lt;n that are coprime to all anti-divisors of n.
 * @author Gregory Morse
 */
public class A241006 extends LambdaSequence {

  /** Construct the sequence. */
  public A241006() {
    super(2, n -> {
      Z product = Z.ONE;
      for (final Z d : A240979.antiDivisors(n)) {
        product = product.multiply(d);
      }
      long count = 0;
      for (long k = 1; k < n; ++k) {
        if (product.gcd(Z.valueOf(k)).isOne()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
