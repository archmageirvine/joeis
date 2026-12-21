package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A320296 Number of series-reduced rooted trees whose leaves form an integer partition of n with no 1's.
 * @author Gregory Morse
 */
public class A320296 extends SeriesReducedTrees {

  @Override
  protected Z advance() {
    return mN == 1 ? Z.ZERO : Z.ONE;
  }
}
