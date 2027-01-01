package irvine.oeis.a280;

import irvine.oeis.a006.A006093;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A280954 Number of integer partitions of n using predecessors of prime numbers.
 * @author Gregory Morse
 */
public class A280954 extends PartSizePartitions {

  /** Construct the sequence. */
  public A280954() {
    super(0, new A006093());
  }
}
