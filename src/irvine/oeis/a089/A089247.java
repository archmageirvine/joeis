package irvine.oeis.a089;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089247 a(n) is the smallest number obtainable by permuting the exponents in the prime factorization of n.
 * @author Gregory Morse
 */
public class A089247 extends LambdaSequence {

  private static Z least(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final int[] exponents = Arrays.stream(primes).mapToInt(fs::getExponent).sorted().toArray();
    Z prod = Z.ONE;
    for (int k = 0; k < primes.length; ++k) {
      prod = prod.multiply(primes[k].pow(exponents[primes.length - 1 - k]));
    }
    return prod;
  }

  /** Construct the sequence. */
  public A089247() {
    super(1, A089247::least);
  }
}
