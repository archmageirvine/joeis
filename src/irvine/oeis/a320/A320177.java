package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A320177 Number of series-reduced rooted identity trees whose leaves are strict integer partitions whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320177 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return sets.add(Functions.DISTINCT_PARTITIONS.z(mN));
  }
}
