package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367399 Number of strict integer partitions of n whose length is not the sum of any two distinct parts.
 * @author Gregory Morse
 */
public class A367399 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367399() {
    super(true, true, p -> !pair(p, p.length));
  }
}
