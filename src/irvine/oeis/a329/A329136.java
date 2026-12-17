package irvine.oeis.a329;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A329136 Number of integer partitions of n whose augmented differences are an aperiodic word.
 * @author Gregory Morse
 */
public class A329136 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A329136() {
    super(0, true, p -> !periodic(p, true));
  }
}
