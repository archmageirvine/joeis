package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A371027 a(n) = Sum_{k=1..n} binomial(n, k) * Pochhammer(1/4, k) * 4^k * a(n - k) for n &gt; 0 and a(0) = 1. Row sums of triangle A371026.
 * @author Gregory Morse
 */
public class A371027 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A371027() {
    super((n, k) -> n, (n, k) -> k, (n, k) -> {
      Z product = Z.ONE;
      for (long j = 1; j <= k; ++j) {
        product = product.multiply(4 * j - 3);
      }
      return product;
    });
  }
}
