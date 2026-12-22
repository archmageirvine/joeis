package irvine.oeis.a105;

import irvine.oeis.ConsecutiveTriplePartitions;

/**
 * A105485 Number of partitions of {1...n} containing 3 strings of 3 consecutive integers, where each string is counted within a block and a string of more than 3 consecutive integers are counted three at a time.
 * @author Gregory Morse
 */
public class A105485 extends ConsecutiveTriplePartitions {

  /** Construct the sequence. */
  public A105485() {
    super(5, 3);
  }
}
