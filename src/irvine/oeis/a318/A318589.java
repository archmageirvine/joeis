package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A318589 Heinz numbers of integer partitions whose sum of reciprocals squared is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A318589 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A318589() {
    super(false, p -> A318588.reciprocalSquares(p).num().equals(Z.ONE));
  }
}
