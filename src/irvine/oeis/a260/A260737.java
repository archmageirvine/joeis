package irvine.oeis.a260;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A260737 Sum of Hamming distances between binary representations of prime factors of n, summed over all nonordered pairs of primes present (with multiplicity) in the prime factorization of n.
 * @author Gregory Morse
 */
public class A260737 extends LambdaSequence {

  private static Z distanceSum(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] p = fs.toZArray();
    long sum = 0;
    for (int i = 0; i < p.length; ++i) {
      for (int j = 0; j < i; ++j) {
        sum += (long) fs.getExponent(p[i]) * fs.getExponent(p[j]) * p[i].xor(p[j]).bitCount();
      }
    }
    return Z.valueOf(sum);
  }

  /** Construct the sequence. */
  public A260737() {
    super(1, A260737::distanceSum);
  }
}
