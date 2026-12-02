package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000961;

/**
 * A358635 Number of partitions of n into at most 2 distinct prime powers (including 1).
 * @author Gregory Morse
 */
public class A358635 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358635() {
    super(0, new A000961(), 2, true, true);
  }
}
