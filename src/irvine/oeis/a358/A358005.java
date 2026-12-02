package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000045;

/**
 * A358005 Number of partitions of n into 5 distinct positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A358005 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358005() {
    super(19, new A000045().skip(2), 5, true, false);
  }
}
