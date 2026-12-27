package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Menage arrangements with one husband assigned to a specified seat.
 * @author Gregory Morse
 */
public class MenageFixedSeat extends LambdaSequence {
  /**
   * Choose the fixed seat.
   * @param seat number of pairs of chairs before the chosen odd seat
   */
  protected MenageFixedSeat(final int seat) {
    super(1, n -> count(Math.toIntExact(n), seat));
  }

  private static Z count(final int n, final int seat) {
    final int other = n - seat - 1;
    if (other <= 0) {
      return Z.ZERO;
    }
    // Deleting the fixed row and column leaves two paths in the forbidden board.
    Z total = Z.ZERO;
    for (int j = 0; j <= seat; ++j) {
      final Z left = Binomial.binomial(2L * seat - j, j);
      for (int k = 0; k <= other; ++k) {
        final Z term = left.multiply(Binomial.binomial(2L * other - k, k))
          .multiply(Functions.FACTORIAL.z(n - 1 - j - k));
        total = ((j + k) & 1) == 0 ? total.add(term) : total.subtract(term);
      }
    }
    return total;
  }
}
