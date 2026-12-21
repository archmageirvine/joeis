package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A319312 Number of series-reduced rooted trees whose leaves are integer partitions whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A319312 extends SeriesReducedTrees {

  @Override
  protected Z advance() {
    return Functions.PARTITIONS.z(mN);
  }
}
