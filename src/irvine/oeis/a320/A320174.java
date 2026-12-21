package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A320174 Number of series-reduced rooted trees whose leaves are constant integer partitions whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320174 extends SeriesReducedTrees {

  @Override
  protected Z advance() {
    return Functions.SIGMA0.z(mN);
  }
}
