package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A175635 a(n) = smallest number m such that decimal expansion of m^2 has exactly (n+1) digits n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A175635 extends FiniteSequence {

  private static int occurrences(long n, final int digit) {
    int count = 0;
    do {
      if (n % 10 == digit) {
        ++count;
      }
      n /= 10;
    } while (n > 0);
    return count;
  }

  /**
   * Construct the sequence.
   * @param extra number of occurrences in addition to the digit itself
   */
  protected A175635(final int extra) {
    super(0, FINITE, new Z[0]);
    for (int d = 0; d <= 9; ++d) {
      long m = 0;
      while (occurrences(m * m, d) != d + extra) {
        ++m;
      }
      add(Z.valueOf(m));
    }
  }

  /** Construct the sequence. */
  public A175635() {
    this(1);
  }
}
