package irvine.oeis.a357;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A357072 Number of partitions of n into at most 4 distinct positive triangular numbers.
 * @author Gregory Morse
 */
public class A357072 extends FixedPartPartition {

  /** Construct the sequence. */
  public A357072() {
    super(0, new A000217().skip(1), 4, true, true);
  }
}
