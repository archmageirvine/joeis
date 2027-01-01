package irvine.oeis.a361;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A361200 Product of the left half (exclusive) of the multiset of prime factors of n; a(1) = 0.
 * @author Gregory Morse
 */
public class A361200 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param left use the smaller factors
   */
  protected A361200(final boolean left) {
    super(1, n -> {
      if (n == 1) {
        return Z.ZERO;
      }
      final FactorSequence fs = Jaguar.factor(n);
      final Z[] primes = fs.toZArray();
      int remaining = Math.toIntExact(fs.bigOmega()) / 2;
      Z product = Z.ONE;
      for (int i = 0; remaining > 0; ++i) {
        final Z p = primes[left ? i : primes.length - 1 - i];
        final int e = Math.min(remaining, fs.getExponent(p));
        product = product.multiply(p.pow(e));
        remaining -= e;
      }
      return product;
    });
  }

  /** Construct the sequence. */
  public A361200() {
    this(true);
  }
}
