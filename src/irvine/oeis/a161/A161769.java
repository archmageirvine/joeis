package irvine.oeis.a161;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A161769 A positive integer k is included if the greatest common divisor of (the sum of the distinct primes dividing k) and (the sum of the exponents in the prime factorization of k) is &gt; 1.
 * @author Gregory Morse
 */
public class A161769 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A161769() {
    super(1, 2, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z sum = Z.ZERO;
      for (final Z p : fs.toZArray()) {
        sum = sum.add(p);
      }
      return sum.gcd(Z.valueOf(fs.bigOmega())).compareTo(Z.ONE) > 0;
    });
  }
}
