package irvine.oeis.a377;

import irvine.math.z.PellConvergents;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A377598 Positive integers D such that the generalized Pell equation X^2 - D Y^2 = -2 is solvable over the integers.
 * @author Gregory Morse
 */
public class A377598 extends FilterSequence {

  // For |k| < sqrt(d) a primitive solution is a convergent. For the
  // small radicands test y = 1 directly, also allowing 1^2 - 1*2^2 = -3.
  private static boolean soluble(final Z d, final int k) {
    final long n = d.longValueExact();
    if (n <= (long) k * k) {
      return (k == -3 && n == 1) || (n + k >= 0 && d.add(k).isSquare());
    }
    return !d.isSquare() && PellConvergents.hasNorm(n, k);
  }

  /**
   * Construct the sequence.
   * @param k squarefree right hand side (-2, -3 or 3)
   */
  protected A377598(final int k) {
    super(1, new A000027(), d -> soluble(d, k));
  }

  /** Construct the sequence. */
  public A377598() {
    this(-2);
  }
}
