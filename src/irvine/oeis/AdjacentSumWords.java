package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts zero-sum words with no zero sums in specified adjacent windows.
 * @author Gregory Morse
 */
public class AdjacentSumWords extends ZeroSumWordTriangle {

  private final boolean mTriples;

  /**
   * Construct the array of word counts, read by antidiagonals.
   * @param triples also forbid triples with sum zero
   */
  public AdjacentSumWords(final boolean triples) {
    super(triples ? 2 : 1, triples ? 3 : 2);
    mTriples = triples;
  }

  @Override
  protected boolean reject(final int bound, final int length, final int previous, final int last, final int digit) {
    return mTriples && length > 0 && last + digit == 2 * bound;
  }

  @Override
  protected int forbiddenPredecessor(final int bound, final int previous, final int last, final int digit) {
    return mTriples ? 3 * bound - last - digit : 2 * bound - digit;
  }

  /**
   * Counts words at a fixed length as the alphabet bound varies.
   */
  public static class FixedLength extends AbstractSequence {
    private final int mLength;
    private final boolean mTriples;
    private Z[] mDifferences;

    /**
     * Construct the counts of fixed-length words with letters in -n..n.
     * @param length length of the words
     * @param triples also forbid triples with sum zero
     */
    public FixedLength(final int length, final boolean triples) {
      super(1);
      mLength = length;
      mTriples = triples;
    }

    private void initialize() {
      // In prefix-sum coordinates, each inclusion-exclusion term is
      // an integral difference-constraints polytope dilated by n.
      // Its Ehrhart polynomial has degree at most length - 1.
      final AdjacentSumWords array = new AdjacentSumWords(mTriples);
      final Z[] values = new Z[mLength];
      for (int k = 0; k < values.length; ++k) {
        values[k] = array.wordCount(mLength, k);
      }
      mDifferences = new Z[values.length];
      for (int d = 0; d < values.length; ++d) {
        mDifferences[d] = values[0];
        for (int k = 0; k + d + 1 < values.length; ++k) {
          values[k] = values[k + 1].subtract(values[k]);
        }
      }
    }

    @Override
    public Z next() {
      if (mDifferences == null) {
        initialize();
      }
      for (int k = 0; k + 1 < mDifferences.length; ++k) {
        mDifferences[k] = mDifferences[k].add(mDifferences[k + 1]);
      }
      return mDifferences[0];
    }
  }
}
