package irvine.oeis.a326;

import irvine.oeis.PartitionRectangleSequence;

/**
 * A326849 Number of integer partitions of n whose length times maximum is a multiple of n.
 * @author Gregory Morse
 */
public class A326849 extends PartitionRectangleSequence {

  /** Construct the sequence. */
  public A326849() {
    super(false, true);
  }

  @Override
  protected boolean accept(final int n, final int length, final int max) {
    return (long) length * max % n == 0;
  }
}
