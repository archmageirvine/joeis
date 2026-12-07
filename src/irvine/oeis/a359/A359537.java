package irvine.oeis.a359;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000045;

/**
 * A359537 Number of partitions of n into at most 2 distinct positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A359537 extends FixedPartPartition {

  /** Construct the sequence. */
  public A359537() {
    super(0, new A000045().skip(2), 2, true, true);
  }
}
