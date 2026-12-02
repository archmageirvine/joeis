package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000961;

/**
 * A347647 Number of partitions of n into at most 6 prime powers (including 1).
 * @author Gregory Morse
 */
public class A347647 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347647() {
    super(0, new A000961(), 6, false, true);
  }
}
