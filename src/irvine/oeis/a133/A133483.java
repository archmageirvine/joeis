package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A133483 A way of splitting the numbers from 1 to 16 into two groups so that the numbers in each group have the same sum, the same sum of squares and the same sum of cubes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A133483 extends FiniteSequence {

  private void search(final int k, final int mask, final int sum, final int squares, final int cubes, final boolean matchCubes, final boolean complement) {
    if (k > 16) {
      if (sum == 0 && squares == 0 && (!matchCubes || cubes == 0)) {
        for (int j = 1; j <= 16; ++j) {
          if (((mask & (1 << j)) != 0) != complement) {
            add(Z.valueOf(j));
          }
        }
      }
      return;
    }
    final int square = k * k;
    final int cube = square * k;
    search(k + 1, mask | (1 << k), sum + k, squares + square, cubes + cube, matchCubes, complement);
    search(k + 1, mask, sum - k, squares - square, cubes - cube, matchCubes, complement);
  }

  /**
   * Construct the sequence.
   * @param matchCubes require equal sums of cubes also
   * @param complement select the part not containing 1
   */
  protected A133483(final boolean matchCubes, final boolean complement) {
    super(1, FINITE, new Z[0]);
    // Put 1 in the first part, then branch in lexicographic order.
    search(2, 1 << 1, 1, 1, 1, matchCubes, complement);
  }

  /** Construct the sequence. */
  public A133483() {
    this(true, false);
  }
}
