package irvine.oeis.a218;

import irvine.math.group.PermutationCycleSubgroups;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218958 Total number of maximal cyclic subgroups of the symmetric group, counting conjugates as distinct.
 * @author Gregory Morse
 */
public class A218958 extends LambdaSequence {

  /** Construct the sequence. */
  public A218958() {
    super(n -> PermutationCycleSubgroups.counts(Math.toIntExact(n), false, true, false).values().stream().reduce(Z.ZERO, Z::add));
  }
}
