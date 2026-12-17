package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367395 Number of strict integer partitions of n whose length is the sum of two distinct parts.
 * @author Gregory Morse
 */
public class A367395 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367395() {
    super(true, false, p -> pair(p, p.length));
  }
}
