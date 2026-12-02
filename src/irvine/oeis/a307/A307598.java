package irvine.oeis.a307;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A307598 Number of partitions of n into 3 distinct positive triangular numbers.
 * @author Gregory Morse
 */
public class A307598 extends FixedPartPartition {

  /** Construct the sequence. */
  public A307598() {
    super(0, new A000217().skip(1), 3, true, false);
  }
}
