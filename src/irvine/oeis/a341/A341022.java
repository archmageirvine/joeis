package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A341022 Number of partitions of n into 5 distinct nonzero triangular numbers.
 * @author Gregory Morse
 */
public class A341022 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341022() {
    super(35, new A000217().skip(1), 5, true, false);
  }
}
