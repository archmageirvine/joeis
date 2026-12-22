package irvine.oeis.a105;

import irvine.oeis.ConsecutiveTriplePartitions;

/**
 * A105484 Number of partitions of {1...n} containing 2 strings of 3 consecutive integers, where each string is counted within a block and a string of more than 3 consecutive integers are counted three at a time.
 * @author Gregory Morse
 */
public class A105484 extends ConsecutiveTriplePartitions {

  /** Construct the sequence. */
  public A105484() {
    super(4, 2);
  }
}
