package irvine.oeis.a325;

import irvine.oeis.recur.PartitionPartProfile;

/**
 * A325506 Product of Heinz numbers over all strict integer partitions of n.
 * @author Gregory Morse
 */
public class A325506 extends PartitionPartProfile {

  /** Construct the sequence. */
  public A325506() {
    super(true, Mode.HEINZ_PRODUCT);
  }
}
