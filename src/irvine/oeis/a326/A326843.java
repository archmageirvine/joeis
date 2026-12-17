package irvine.oeis.a326;

import irvine.oeis.PartitionRectangleSequence;

/**
 * A326843 Number of integer partitions of n whose length and maximum both divide n.
 * @author Gregory Morse
 */
public class A326843 extends PartitionRectangleSequence {

  /** Construct the sequence. */
  public A326843() {
    super(false, true);
  }

  @Override
  protected boolean accept(final int n, final int length, final int max) {
    return n % length == 0 && n % max == 0;
  }
}
