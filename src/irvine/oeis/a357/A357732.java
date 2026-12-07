package irvine.oeis.a357;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000045;

/**
 * A357732 Number of partitions of n into 3 distinct positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A357732 extends FixedPartPartition {

  /** Construct the sequence. */
  public A357732() {
    super(6, new A000045().skip(2), 3, true, false);
  }
}
