package irvine.oeis;

import java.util.Arrays;

/**
 * Counts arrays in which edge-neighboring 2 by 2 blocks have different scores.
 * The score is a linear combination of each block's four sorted values.
 * @author Gregory Morse
 */
public class RankedBlockColorArray extends BlockProfileArray {

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param alphabet number of nonnegative values
   * @param min coefficient of the smallest value
   * @param lower coefficient of the lower median
   * @param upper coefficient of the upper median
   * @param max coefficient of the largest value
   */
  public RankedBlockColorArray(final int alphabet, final int min, final int lower, final int upper, final int max) {
    super(alphabet, Comparison.UNEQUAL_SCORE, Comparison.UNEQUAL_SCORE, true, scores(alphabet, min, lower, upper, max));
  }

  private static TileScore scores(final int alphabet, final int... coefs) {
    final int span = (alphabet - 1) * Arrays.stream(coefs).map(Math::abs).sum();
    if (span >= 16) {
      throw new IllegalArgumentException("Block score range exceeds the representation");
    }
    final int shift = (alphabet - 1) * Arrays.stream(coefs).filter(k -> k < 0).sum();
    return (a, b, c, d, required) -> EqualRankedBlockSequence.score(new int[] {a, b, c, d}, coefs) - shift;
  }
}
