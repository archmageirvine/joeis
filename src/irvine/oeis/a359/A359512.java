package irvine.oeis.a359;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000045;

/**
 * A359512 Number of partitions of n into at most 3 positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A359512 extends FixedPartPartition {

  /** Construct the sequence. */
  public A359512() {
    super(0, new A000045().skip(2), 3, false, true);
  }
}
