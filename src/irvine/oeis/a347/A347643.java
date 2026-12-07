package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000961;

/**
 * A347643 Number of partitions of n into at most 2 prime powers (including 1).
 * @author Gregory Morse
 */
public class A347643 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347643() {
    super(0, new A000961(), 2, false, true);
  }
}
