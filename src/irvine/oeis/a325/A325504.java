package irvine.oeis.a325;

import irvine.oeis.recur.PartitionPartProfile;

/**
 * A325504 Product of products of parts over all strict integer partitions of n.
 * @author Gregory Morse
 */
public class A325504 extends PartitionPartProfile {

  /** Construct the sequence. */
  public A325504() {
    super(true, Mode.PART_PRODUCT);
  }
}
