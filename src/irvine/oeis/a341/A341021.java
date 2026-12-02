package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A341021 Number of partitions of n into 4 distinct nonzero triangular numbers.
 * @author Gregory Morse
 */
public class A341021 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341021() {
    super(20, new A000217().skip(1), 4, true, false);
  }
}
