package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A320295 Number of series-reduced rooted trees whose leaves are non-singleton integer partitions whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320295 extends SeriesReducedTrees {

  @Override
  protected Z advance() {
    return Functions.PARTITIONS.z(mN).subtract(1);
  }
}
