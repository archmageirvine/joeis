package irvine.oeis.a153;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A153212 A permutation of the natural numbers: in the prime factorization of n, swap each prime's index difference (from the previous distinct prime that divides n) and the prime's power.
 * @author Gregory Morse
 */
public class A153212 extends LambdaSequence {

  private static Z swap(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    long prev = 0;
    long q = 0;
    Z prod = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final long index = Functions.PRIME_PI.l(p);
      q += fs.getExponent(p);
      prod = prod.multiply(Functions.PRIME.z(q).pow(index - prev));
      prev = index;
    }
    return prod;
  }

  /** Construct the sequence. */
  public A153212() {
    super(1, A153212::swap);
  }
}
