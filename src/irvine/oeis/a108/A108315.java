package irvine.oeis.a108;

import irvine.factor.util.FactorUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A108315 Composite numbers n such that a^v + b^v + c^v + ... is prime, where a*b*c* ... is the prime factorization of n and v is the number of primes dividing n (counted with repetition).
 * @author Gregory Morse
 */
public class A108315 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A108315() {
    super(1, 1, n -> {
      final long v = Functions.BIG_OMEGA.l(n);
      return v > 1 && FactorUtils.iterate(n, Z.ZERO, (sum, p, e) -> sum.add(p.pow(v).multiply(e))).isProbablePrime();
    });
  }
}
