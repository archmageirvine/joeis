package irvine.oeis.a329;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A329144 Number of integer partitions of n whose differences are a periodic word.
 * @author Gregory Morse
 */
public class A329144 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A329144() {
    super(1, false, p -> periodic(p, false));
  }
}
