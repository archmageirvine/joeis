package irvine.oeis.a048;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048246 Number of distinct 3-colorings (X, O and blank) of 3 X 3 grid with floor((n+1)/2) X's, floor(n/2) O's and 9 - n blanks.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048246 extends FiniteSequence {

  // Each cycle must be blank, all X, or all O.
  /** Count fixed colorings by cycle structure. */
  public static long fixed(final int x, final int o, final int singles, final int pairs, final int fours) {
    if (x == 0 && o == 0) {
      return 1;
    }
    if (x < 0 || o < 0 || x + o > singles + 2 * pairs + 4 * fours) {
      return 0;
    }
    if (fours > 0) {
      return fixed(x, o, singles, pairs, fours - 1) + fixed(x - 4, o, singles, pairs, fours - 1) + fixed(x, o - 4, singles, pairs, fours - 1);
    }
    if (pairs > 0) {
      return fixed(x, o, singles, pairs - 1, 0) + fixed(x - 2, o, singles, pairs - 1, 0) + fixed(x, o - 2, singles, pairs - 1, 0);
    }
    return Binomial.binomial(singles, x).longValue() * Binomial.binomial(singles - x, o).longValue();
  }

  /** Construct the sequence. */
  public A048246() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 9; ++n) {
      final int x = (n + 1) / 2;
      final int o = n / 2;
      // Identity, four reflections, half-turn and two quarter-turns.
      add(Z.valueOf((fixed(x, o, 9, 0, 0) + 4 * fixed(x, o, 3, 3, 0) + fixed(x, o, 1, 4, 0) + 2 * fixed(x, o, 1, 0, 2)) / 8));
    }
  }
}
