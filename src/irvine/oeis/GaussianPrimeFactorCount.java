package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Count first-quadrant Gaussian prime factors together with a nontrivial unit.
 * @author Gregory Morse
 */
public final class GaussianPrimeFactorCount {

  private GaussianPrimeFactorCount() { }

  /**
   * Return the exact count.
   */
  public static Z count(final long n, final boolean distinct) {
    if (n == 1) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    long count = 0;
    long rotated = 0;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (p.equals(Z.TWO)) {
        count += distinct ? 1 : 2L * e;
        rotated += e;
      } else if (p.mod(4) == 3) {
        count += distinct ? 1 : e;
      } else {
        count += distinct ? 2 : 2L * e;
        rotated += e;
      }
    }
    return Z.valueOf(count + ((rotated & 3) == 0 ? 0 : 1));
  }
}
