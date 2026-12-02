package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000961;

/**
 * A358636 Number of partitions of n into at most 3 distinct prime powers (including 1).
 * @author Gregory Morse
 */
public class A358636 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358636() {
    super(0, new A000961(), 3, true, true);
  }
}
