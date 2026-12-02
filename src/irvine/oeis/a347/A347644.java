package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000961;

/**
 * A347644 Number of partitions of n into at most 3 prime powers (including 1).
 * @author Gregory Morse
 */
public class A347644 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347644() {
    super(0, new A000961(), 3, false, true);
  }
}
