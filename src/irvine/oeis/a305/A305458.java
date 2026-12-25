package irvine.oeis.a305;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A305458 In primorial base: a(n) is obtained by replacing each nonzero digit of n with its product with the nonzero digits at lower indices (See Comments for precise definition).
 * @author Gregory Morse
 */
public class A305458 extends LambdaSequence {

  /** Construct the sequence. */
  public A305458() {
    super(0, n -> transform(n, false));
  }

  static Z transform(final long n, final boolean invert) {
    final List<Z> digits = new ArrayList<>(PrimorialDigits.digits(Z.valueOf(n)));
    Z product = Z.ONE;
    for (int k = digits.size() - 1; k >= 0; --k) {
      final Z d = digits.get(k);
      if (!d.isZero()) {
        final Z p = Functions.PRIME.z(digits.size() - k);
        if (invert) {
          final Z x = d.multiply(product.modInverse(p)).mod(p);
          digits.set(k, x);
          product = product.multiply(x);
        } else {
          product = product.multiply(d);
          digits.set(k, product.mod(p));
        }
      }
    }
    return PrimorialDigits.value(digits);
  }
}
