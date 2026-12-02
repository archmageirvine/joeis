package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000961;

/**
 * A347646 Number of partitions of n into at most 5 prime powers (including 1).
 * @author Gregory Morse
 */
public class A347646 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347646() {
    super(0, new A000961(), 5, false, true);
  }
}
