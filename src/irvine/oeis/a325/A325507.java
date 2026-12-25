package irvine.oeis.a325;

import irvine.oeis.recur.PartitionPartProfile;

/**
 * A325507 Heinz number of the integer partition whose parts are the multiplicities in the multiset union of all integer partitions of n.
 * @author Gregory Morse
 */
public class A325507 extends PartitionPartProfile {

  /** Construct the sequence. */
  public A325507() {
    super(false, Mode.MULTIPLICITIES);
  }
}
