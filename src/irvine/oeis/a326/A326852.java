package irvine.oeis.a326;

import irvine.oeis.PartitionRectangleSequence;

/**
 * A326852 Number of non-constant integer partitions of n whose length and maximum both divide n.
 * @author Gregory Morse
 */
public class A326852 extends PartitionRectangleSequence {

  /** Construct the sequence. */
  public A326852() {
    super(false, false);
  }

  @Override
  protected boolean accept(final int n, final int length, final int max) {
    return n % length == 0 && n % max == 0 && (long) length * max != n;
  }
}
