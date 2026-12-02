package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000045;

/**
 * A358007 Number of partitions of n into 7 distinct positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A358007 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358007() {
    super(53, new A000045().skip(2), 7, true, false);
  }
}
