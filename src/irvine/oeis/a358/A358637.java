package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000961;

/**
 * A358637 Number of partitions of n into at most 4 distinct prime powers (including 1).
 * @author Gregory Morse
 */
public class A358637 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358637() {
    super(0, new A000961(), 4, true, true);
  }
}
