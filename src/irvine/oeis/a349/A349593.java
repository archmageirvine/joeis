package irvine.oeis.a349;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A349593 Square array read by downward diagonals: for n &gt;= 0, k &gt;= 1, T(n,k) is the period of {binomial(N,n) mod k: N in Z}.
 * @author Gregory Morse
 */
public class A349593 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A349593() {
    super(0, 0, 1, -1);
  }

  /**
   * Least period of binomial(N, n) modulo m as N varies.
   * @param n lower index
   * @param m positive modulus
   * @return the period
   */
  public static Z period(final long n, final long m) {
    if (n == 0) {
      return Z.ONE;
    }
    // For each p | m multiply by the largest power of p not exceeding n.
    Z period = Z.valueOf(m);
    for (final Z p : Jaguar.factor(m).toZArray()) {
      final long prime = p.longValueExact();
      long q = n;
      while (q >= prime) {
        q /= prime;
        period = period.multiply(p);
      }
    }
    return period;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return period(n, k);
  }
}
