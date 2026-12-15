package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Numbers with a prescribed small number of partitions into five positive squares.
 * @author Gregory Morse
 */
public final class FiveSquareCounts {

  private FiveSquareCounts() { }

  // Above 10004, subtract 1 or 4 to leave odd m > 10000. Jacobi gives
  // at least 8m ordered signed four-square representations. At most
  // 4(2 sqrt(m)+1) 8 m^(1/4) have a zero: r2(t) <= 8 m^(1/4) for 0 <= t <= m
  // by the two-square formula (for primes 1 mod 4, (e+1)/p^(e/4) <= 1
  // except at 5 and 13, whose maximal factors are 3/sqrt(5) and 2/13^(1/4)).
  // More than 10 * 16 * 24 remain, giving over ten distinct partitions
  // even after adjoining the fixed square.
  private static final int LIMIT = 10004;

  /**
   * Compute the complete list for a given multiplicity.
   * @param ways number of representations (1 to 10)
   * @return numbers in increasing order
   */
  public static List<Z> numbers(final int ways) {
    if (ways < 1 || ways > 10) {
      throw new IllegalArgumentException();
    }
    final int[][] counts = new int[6][LIMIT + 1];
    counts[0][0] = 1;
    for (int i = 1; i * i <= LIMIT; ++i) {
      for (int k = 1; k <= 5; ++k) {
        for (int n = i * i; n <= LIMIT; ++n) {
          counts[k][n] = Math.min(ways + 1, counts[k][n] + counts[k - 1][n - i * i]);
        }
      }
    }
    final List<Z> res = new ArrayList<>();
    for (int n = 5; n <= LIMIT; ++n) {
      if (counts[5][n] == ways) {
        res.add(Z.valueOf(n));
      }
    }
    return res;
  }
}
