package irvine.oeis.a212;

import irvine.math.Comparators;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A212359 Partition array for the number of representative necklaces (only cyclic symmetry) with n beads, each available in n colors. Only the color type (signature) matters.
 * @author Gregory Morse
 */
public class A212359 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A212359() {
    super(1, Comparators.ABRAHAM_STEGUN, false, p -> necklaces(p, false));
  }
}
