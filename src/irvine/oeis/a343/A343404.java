package irvine.oeis.a343;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A343404 For any number n with representation (d_w, ..., d_1) in primorial base, a(n) is the least number m such that m mod prime(k) = d_k for k = 1..w (where prime(k) denotes the k-th prime number).
 * @author Gregory Morse
 */
public class A343404 extends LambdaSequence {

  /** Construct the sequence. */
  public A343404() {
    super(0, A343404::combine);
  }

  private static Z combine(final long n) {
    final List<Z> digits = PrimorialDigits.digits(Z.valueOf(n));
    Z result = Z.ZERO;
    Z product = Z.ONE;
    for (int k = 1; k <= digits.size(); ++k) {
      final Z p = Functions.PRIME.z(k);
      final Z d = digits.get(digits.size() - k);
      final Z t = d.subtract(result).multiply(product.modInverse(p)).mod(p);
      result = result.add(product.multiply(t));
      product = product.multiply(p);
    }
    return result;
  }
}
