package irvine.oeis.a105;

import irvine.oeis.ConsecutiveTriplePartitions;

/**
 * A105483 Number of partitions of {1...n} containing one string of 3 consecutive integers, counted within a block.
 * @author Gregory Morse
 */
public class A105483 extends ConsecutiveTriplePartitions {

  /** Construct the sequence. */
  public A105483() {
    super(3, 1);
  }
}
