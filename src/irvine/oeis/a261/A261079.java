package irvine.oeis.a261;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261079 Sum of index differences between prime factors of n, summed over all unordered pairs of primes present (with multiplicity) in the prime factorization of n.
 * @author Gregory Morse
 */
public class A261079 extends LambdaSequence {

  private static Z distanceSum(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z result = Z.ZERO;
    Z sum = Z.ZERO;
    long count = 0;
    for (final Z p : fs.toZArray()) {
      final Z i = Functions.PRIME_PI.z(p);
      final int e = fs.getExponent(p);
      result = result.add(i.multiply(count).subtract(sum).multiply(e));
      sum = sum.add(i.multiply(e));
      count += e;
    }
    return result;
  }

  /** Construct the sequence. */
  public A261079() {
    super(1, A261079::distanceSum);
  }
}
