package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000045;

/**
 * A358006 Number of partitions of n into 6 distinct positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A358006 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358006() {
    super(32, new A000045().skip(2), 6, true, false);
  }
}
