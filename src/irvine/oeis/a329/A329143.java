package irvine.oeis.a329;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A329143 Number of integer partitions of n whose augmented differences are a periodic word.
 * @author Gregory Morse
 */
public class A329143 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A329143() {
    super(0, false, p -> periodic(p, true));
  }
}
