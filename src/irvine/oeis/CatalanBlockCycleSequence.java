package irvine.oeis;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.UnaryOperator;

import irvine.lisp.SExpression;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Cycle statistics of a size-preserving permutation of the Catalan trees.
 * @author Gregory Morse
 */
public class CatalanBlockCycleSequence extends Sequence0 {

  private final UnaryOperator<SExpression> mPermutation;
  private final Function<int[], Z> mStatistic;
  private int mN = -1;

  /**
   * Construct the statistics for successive Catalan size classes.
   * @param permutation tree transformation
   * @param statistic statistic of a permutation of zero-based indices
   */
  protected CatalanBlockCycleSequence(final UnaryOperator<SExpression> permutation, final Function<int[], Z> statistic) {
    mPermutation = permutation;
    mStatistic = statistic;
  }

  private static int enumerate(final Z[] words, final int start, final int open, final int close, final Z prefix) {
    if (close == 0) {
      words[start] = prefix;
      return start + 1;
    }
    // Generate fixed-size balanced words in increasing order without retaining a prefix frontier.
    final Z next = prefix.multiply2();
    final int index = close > open ? enumerate(words, start, open, close - 1, next) : start;
    return open > 0 ? enumerate(words, index, open - 1, close, next.add(1)) : index;
  }

  @Override
  public Z next() {
    final int[] block = new int[Functions.CATALAN.i(++mN)];
    final Z[] words = new Z[block.length];
    enumerate(words, 0, mN, mN, Z.ZERO);
    for (int k = 0; k < block.length; ++k) {
      final Z image = mPermutation.apply(SExpression.binexp2pars(words[k])).toZ();
      block[k] = Arrays.binarySearch(words, image);
      if (block[k] < 0) {
        throw new IllegalStateException("Tree transformation does not preserve size");
      }
    }
    return mStatistic.apply(block);
  }
}
