package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A320293 Number of series-reduced rooted trees whose leaves are integer partitions whose multiset union is an integer partition of n with no 1's.
 * @author Gregory Morse
 */
public class A320293 extends SeriesReducedTrees {

  @Override
  protected Z advance() {
    return Functions.PARTITIONS.z(mN).subtract(Functions.PARTITIONS.z(mN - 1));
  }
}
