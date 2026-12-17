package irvine.oeis.a329;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A329137 Number of integer partitions of n whose differences are an aperiodic word.
 * @author Gregory Morse
 */
public class A329137 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A329137() {
    super(0, true, p -> !periodic(p, false));
  }
}
