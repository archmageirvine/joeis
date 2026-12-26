package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A284592 Square array read by antidiagonals: T(n,k) is the number of pairs of partitions of n and k respectively, such that the pair of partitions have no part in common.
 * @author Gregory Morse
 */
public class A284592 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A284592() {
    super(0, 0, 0, 1);
    hasRAM(true);
  }

  private Z coefficient(final int m, final int n) {
    return Functions.PARTITIONS.z(m).multiply(Functions.PARTITIONS.z(n));
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    final int min = Math.min(m, n);
    Z total = coefficient(m, n);
    // P(x)P(y)/P(x*y): Euler's pentagonal coefficients act along the diagonal.
    for (long j = 1; ; ++j) {
      final long lo = j * (3 * j - 1) / 2;
      if (lo > min) {
        return total;
      }
      final long hi = lo + j;
      Z term = coefficient(m - (int) lo, n - (int) lo);
      if (hi <= min) {
        term = term.add(coefficient(m - (int) hi, n - (int) hi));
      }
      total = (j & 1) == 1 ? total.subtract(term) : total.add(term);
    }
  }
}
