package irvine.oeis.a218;

import irvine.math.group.PermutationCycleSubgroups;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218949 Number of maximal cyclic conjugacy classes of subgroups of the alternating group.
 * @author Gregory Morse
 */
public class A218949 extends LambdaSequence {

  /** Construct the sequence. */
  public A218949() {
    super(n -> PermutationCycleSubgroups.counts(Math.toIntExact(n), true, true, true).values().stream().reduce(Z.ZERO, Z::add));
  }
}
