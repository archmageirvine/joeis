package irvine.oeis.a402;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A402341 Central (largest) coefficient of (1 + x + x^2 + ... + x^15)^n.
 * @author Gregory Morse
 */
public class A402341 extends LambdaSequence {

  /** Construct the sequence. */
  public A402341() {
    super(0, A402341::central);
  }

  private static Z central(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    final long h = Math.multiplyExact(15, n) / 2;
    final long last = h / 16;
    long top = n - 1 + h;
    Z binomial = Binomial.binomial(top, n - 1);
    Z choose = Z.ONE;
    Z sum = Z.ZERO;
    for (long j = 0; ; ++j) {
      final Z term = choose.multiply(binomial);
      sum = (j & 1) == 0 ? sum.add(term) : sum.subtract(term);
      if (j == last) {
        return sum;
      }
      // Advance the two binomial factors of the inclusion-exclusion sum.
      Z numerator = Z.ONE;
      Z denominator = Z.ONE;
      for (int step = 0; step < 16; ++step) {
        numerator = numerator.multiply(top - n + 1);
        denominator = denominator.multiply(top--);
      }
      binomial = binomial.multiply(numerator).divide(denominator);
      choose = choose.multiply(n - j).divide(j + 1);
    }
  }
}
