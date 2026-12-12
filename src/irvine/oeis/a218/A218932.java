package irvine.oeis.a218;

import irvine.math.group.PermutationCycleSubgroups;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218932 Number of maximal cyclic conjugacy classes of subgroups of the symmetric group.
 * @author Gregory Morse
 */
public class A218932 extends LambdaSequence {

  /** Construct the sequence. */
  public A218932() {
    super(n -> PermutationCycleSubgroups.counts(Math.toIntExact(n), false, true, true).values().stream().reduce(Z.ZERO, Z::add));
  }
}
