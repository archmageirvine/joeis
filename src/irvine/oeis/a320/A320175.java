package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A320175 Number of series-reduced rooted trees whose leaves are strict integer partitions whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320175 extends SeriesReducedTrees {

  @Override
  protected Z advance() {
    return Functions.DISTINCT_PARTITIONS.z(mN);
  }
}
