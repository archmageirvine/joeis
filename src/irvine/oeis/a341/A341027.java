package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A341027 Number of partitions of n into 10 distinct nonzero triangular numbers.
 * @author Gregory Morse
 */
public class A341027 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341027() {
    super(220, new A000217().skip(1), 10, true, false);
  }
}
