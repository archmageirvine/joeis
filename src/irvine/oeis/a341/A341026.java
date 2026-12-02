package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A341026 Number of partitions of n into 9 distinct nonzero triangular numbers.
 * @author Gregory Morse
 */
public class A341026 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341026() {
    super(165, new A000217().skip(1), 9, true, false);
  }
}
