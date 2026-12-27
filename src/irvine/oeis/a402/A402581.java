package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A402581 Primorial base mongrel derivative: Compute otherwise like A327860, but take the exponents e from the prime factorization of n, like A003415 (arithmetic derivative) does.
 * @author Gregory Morse
 */
public class A402581 extends LambdaSequence {

  private static final Fast PRIME = new Fast();

  /** Construct the sequence. */
  public A402581() {
    this(false);
  }

  /**
   * Choose the derivative or its reduced logarithmic form.
   * @param reduced true to take the numerator of the logarithmic derivative
   */
  protected A402581(final boolean reduced) {
    super(1, n -> truncatedDerivative(n, reduced));
  }

  private static Z truncatedDerivative(final long n, final boolean reduced) {
    long radix = 2;
    for (long digits = n / radix; digits > 0; digits /= radix) {
      radix = PRIME.nextPrime(radix);
    }
    final Z bound = Z.valueOf(radix);
    final FactorSequence fs = Jaguar.factor(n);
    Z product = Z.ONE;
    Z derivative = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      if (p.compareTo(bound) > 0) {
        break;
      }
      final int exponent = fs.getExponent(p);
      final Z power = p.pow(exponent);
      derivative = derivative.multiply(power).add(product.multiply(power.divide(p)).multiply(exponent));
      product = product.multiply(power);
    }
    return reduced ? derivative.divide(derivative.gcd(product)) : derivative;
  }
}
