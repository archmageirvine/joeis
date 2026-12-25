package irvine.oeis.a325;

import irvine.oeis.recur.PartitionPartProfile;

/**
 * A325513 Heinz number of the integer partition whose parts are the multiplicities in the multiset union of all strict integer partitions of n.
 * @author Gregory Morse
 */
public class A325513 extends PartitionPartProfile {

  /** Construct the sequence. */
  public A325513() {
    super(true, Mode.MULTIPLICITIES);
  }
}
