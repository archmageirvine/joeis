package irvine.oeis.a218;

import irvine.math.group.PermutationCycleSubgroups;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218963 Total number of maximal cyclic subgroups of the alternating group, counting conjugates as distinct.
 * @author Gregory Morse
 */
public class A218963 extends LambdaSequence {

  /** Construct the sequence. */
  public A218963() {
    super(n -> PermutationCycleSubgroups.counts(Math.toIntExact(n), true, true, false).values().stream().reduce(Z.ZERO, Z::add));
  }
}
