package irvine.oeis.a159;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001001;

/**
 * A159842 Number of symmetrically-distinct supercells (sublattices) of the fcc and bcc lattices (n is the "volume factor" of the supercell).
 * @author Gregory Morse
 */
public class A159842 extends A001001 {

  private long mN = 0;

  private long chi3(final long n) {
    return n % 3 == 2 ? -1 : n % 3;
  }

  private long chi4(final long n) {
    return (n & 1) == 0 ? 0 : 2 - (n & 3);
  }

  @Override
  public Z next() {
    // Hanany, Orlando and Reffert, Section 6.3. Factor out the
    // common divisor-count convolution in the nonidentity terms.
    Z sum = super.next();
    for (final Z div : Jaguar.factor(++mN).divisors()) {
      final long d = div.longValue();
      Z t = div.multiply(9).add(8 * chi3(d) + 6 * chi4(d));
      if (d % 2 == 0) {
        t = t.subtract(Z.valueOf(d / 2).multiply(9)).subtract(6 * chi4(d / 2));
      }
      if (d % 4 == 0) {
        t = t.add(div.multiply(9)).add(12 * chi4(d / 4));
      }
      if (d % 3 == 0) {
        t = t.subtract(8 * chi3(d / 3));
      }
      if (d % 9 == 0) {
        t = t.add(24 * chi3(d / 9));
      }
      sum = sum.add(t.multiply(Functions.SIGMA0.z(mN / d)));
    }
    return sum.divide(24);
  }
}
