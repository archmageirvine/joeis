package irvine.oeis.a178;

import java.util.Map;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A178908 GF(2) sum of divisors of n.
 * @author Gregory Morse
 */
public class A178908 extends LambdaSequence {

  /** Construct the sequence. */
  public A178908() {
    super(1, n -> {
      Z product = Z.ONE;
      for (final Map.Entry<Z, Integer> e : BinaryPolynomial.factor(Z.valueOf(n)).entrySet()) {
        // Evaluate 1 + p + ... + p^e over GF(2).
        Z sum = Z.ONE;
        for (int k = 0; k < e.getValue(); ++k) {
          sum = BinaryPolynomial.multiply(sum, e.getKey()).xor(Z.ONE);
        }
        product = BinaryPolynomial.multiply(product, sum);
      }
      return product;
    });
  }
}
