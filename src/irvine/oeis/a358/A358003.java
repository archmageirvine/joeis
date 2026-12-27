package irvine.oeis.a358;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A358003 Least composite number k such that there are n digits in the intersection of the sets of digits of k and of the juxtaposition of prime factors of k (apart from multiplicity).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A358003 extends FiniteSequence {

  /** Construct the sequence. */
  public A358003() {
    super(0, FINITE, new int[0]);
    long start = 1;
    for (int n = 0; n <= 10; ++n) {
      if (n >= 2) {
        // Least number with n distinct digits is 10, 102, 1023, ...
        start = 10 * start + (n == 2 ? 0 : n - 1);
      }
      for (long k = Math.max(4, start); ; ++k) {
        final int mask = digits(k);
        if (Integer.bitCount(mask) >= n) {
          final FactorSequence fs = Jaguar.factor(k);
          if (fs.bigOmega() > 1) {
            int factors = 0;
            for (final Z p : fs.toZArray()) {
              factors |= digits(p.longValue());
            }
            if (Integer.bitCount(mask & factors) == n) {
              add(Z.valueOf(k));
              break;
            }
          }
        }
      }
    }
  }

  private static int digits(long n) {
    int mask = 0;
    while (n > 0) {
      mask |= 1 << (n % 10);
      n /= 10;
    }
    return mask;
  }
}
