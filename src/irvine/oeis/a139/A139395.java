package irvine.oeis.a139;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A139395 Decimal expansion of the sum 1/p(1) + 1/(p(2)*p(3)) + 1/(p(4)*p(5)*p(6)) + ..., where p(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A139395 extends DecimalExpansionSequence {

  protected A139395(final boolean alternating) {
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        final Fast primes = new Fast();
        long p = 1;
        final int guard = 6 + Integer.SIZE - Integer.numberOfLeadingZeros(Math.max(1, -precision));
        final Z unit = Z.ONE.shiftLeft(guard - precision);
        Z sum = Z.ZERO;
        for (int k = 1; ; ++k) {
          Z product = Z.ONE;
          for (int j = 0; j < k; ++j) {
            p = primes.nextPrime(p);
            product = product.multiply(p);
          }
          // Each successive product is more than twice the previous one.
          final Z t = unit.divide(product);
          if (t.isZero()) {
            return scale(sum, -guard);
          }
          sum = sum.signedAdd(!alternating || (k & 1) != 0, t);
        }
      }
    });
  }

  /** Construct the sequence. */
  public A139395() {
    this(false);
  }
}
