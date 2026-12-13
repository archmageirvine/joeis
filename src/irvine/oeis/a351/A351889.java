package irvine.oeis.a351;

import java.util.Arrays;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A351889 Table T(n,k) read by downward antidiagonals: period of n-step Fibonacci numbers mod k, n &gt;= 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A351889 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A351889() {
    super(1, 1, 1, -1);
  }

  /**
   * Compute the period of the n-step Fibonacci numbers modulo m.
   * @param n number of steps
   * @param m positive modulus
   * @return the period
   */
  public static Z period(final int n, final long m) {
    if (n == 1 || m == 1) {
      return Z.ONE;
    }
    final int[] coefficients = new int[n];
    Arrays.fill(coefficients, 1);
    final int[] seed = new int[n];
    seed[n - 1] = 1;
    return new LinearRecurrencePeriod(coefficients, seed).period(Z.valueOf(m));
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return period(n, k);
  }
}
