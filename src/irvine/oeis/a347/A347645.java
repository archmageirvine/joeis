package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000961;

/**
 * A347645 Number of partitions of n into at most 4 prime powers (including 1).
 * @author Gregory Morse
 */
public class A347645 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347645() {
    super(0, new A000961(), 4, false, true);
  }
}
