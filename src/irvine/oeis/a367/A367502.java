package irvine.oeis.a367;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367502 Sum of the final digits of the prime power divisors (p^k, k&gt;=0) of n.
 * @author Gregory Morse
 */
public class A367502 extends LambdaSequence {

  /** Construct the sequence. */
  public A367502() {
    super(1, A367502::compute);
  }

  private static Z compute(final long n) {
    final var factors = Jaguar.factor(n);
    long sum = 1;
    for (final Z p : factors.toZArray()) {
      final long digit = p.mod(10);
      long d = 1;
      for (int e = 0; e < factors.getExponent(p); ++e) {
        d = (d * digit) % 10;
        sum += d;
      }
    }
    return Z.valueOf(sum);
  }
}
