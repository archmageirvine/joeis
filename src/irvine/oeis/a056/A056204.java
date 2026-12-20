package irvine.oeis.a056;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A056204 Number of n X 5 binary matrices under row and column permutations and column complementations.
 * @author Sean A. Irvine
 */
public class A056204 extends IntegerGfSequence {

  private static final long[] NUM = {1, 231, 20, 520, 60, 80, 720, 160, 320, 240, 480, 240, 384, 384};
  private static final int[][] DEN_A = {{1}, {2}, {1, 2}, {4}, {1, 2}, {1, 3}, {2, 6}, {1, 2, 3, 6},
    {4, 12}, {1, 2, 4}, {8}, {2, 4}, {1, 5}, {2, 10}};
  private static final int[][] DEN_B = {{32}, {16}, {16, 8}, {8}, {8, 12}, {8, 8}, {4, 4}, {4, 2, 4, 2},
    {2, 2}, {4, 2, 6}, {4}, {4, 6}, {2, 6}, {1, 3}};

  // Burnside average of the generating functions for the cycle types.
  private static Series<Q> gf(final long[] weights, final int[][] lengths, final int[][] counts, final int order) {
    Series<Q> sum = SQ.zero();
    for (int k = 0; k < weights.length; ++k) {
      Series<Q> den = SQ.one();
      for (int j = 0; j < lengths[k].length; ++j) {
        den = SQ.multiply(den, SQ.pow(SQ.oneMinusXToTheN(lengths[k][j]), counts[k][j]));
      }
      sum = SQ.add(sum, SQ.divide(SQ.create(new Q(weights[k])), den));
    }
    return SQ.divide(sum, new Q(order));
  }

  A056204(final long[] weights, final int[][] lengths, final int[][] counts, final int order) {
    super(0, gf(weights, lengths, counts, order));
  }

  /** Construct the sequence. */
  public A056204() {
    this(NUM, DEN_A, DEN_B, 3840);
  }
}
