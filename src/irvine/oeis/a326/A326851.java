package irvine.oeis.a326;

import irvine.oeis.PartitionRectangleSequence;

/**
 * A326851 Number of strict integer partitions of n whose length and maximum both divide n.
 * @author Gregory Morse
 */
public class A326851 extends PartitionRectangleSequence {

  /** Construct the sequence. */
  public A326851() {
    super(true, true);
  }

  @Override
  protected boolean accept(final int n, final int length, final int max) {
    return n % length == 0 && n % max == 0;
  }
}
