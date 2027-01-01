package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A369877 Prime numbers p such that the product of their prime digits is equal to the product of their nonprime digits, where p has at least one prime digit.
 * @author Gregory Morse
 */
public class A369877 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A369877() {
    super(1, true, false, "1234689", (digits, sum, product) -> {
      // Neither 5 nor 7 divides a product of nonprime nonzero digits.
      Z primes = Z.ONE;
      for (final char c : digits) {
        if (c == '2' || c == '3') {
          primes = primes.multiply(c - '0');
        }
      }
      return !primes.isOne() && primes.square().equals(product);
    });
  }

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (!n.isProbablePrime());
    return n;
  }
}
