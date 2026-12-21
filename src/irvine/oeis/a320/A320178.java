package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A320178 Number of series-reduced rooted identity trees whose leaves are constant integer partitions whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320178 extends SelfWeighSequence {

  @Override
  protected Z term(final Z sets) {
    return sets.add(Functions.SIGMA0.z(mN));
  }
}
