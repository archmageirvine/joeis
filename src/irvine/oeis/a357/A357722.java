package irvine.oeis.a357;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000045;

/**
 * A357722 Number of partitions of n into 4 distinct positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A357722 extends FixedPartPartition {

  /** Construct the sequence. */
  public A357722() {
    super(11, new A000045().skip(2), 4, true, false);
  }
}
