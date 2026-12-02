package irvine.oeis.a357;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A357071 Number of partitions of n into at most 3 distinct positive triangular numbers.
 * @author Gregory Morse
 */
public class A357071 extends FixedPartPartition {

  /** Construct the sequence. */
  public A357071() {
    super(0, new A000217().skip(1), 3, true, true);
  }
}
