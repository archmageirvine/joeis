package irvine.oeis.a325;

import irvine.oeis.recur.PartitionPartProfile;

/**
 * A325501 Product of Heinz numbers over all integer partitions of n.
 * @author Gregory Morse
 */
public class A325501 extends PartitionPartProfile {

  /** Construct the sequence. */
  public A325501() {
    super(false, Mode.HEINZ_PRODUCT);
  }
}
