package irvine.oeis.a357;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A357070 Number of partitions of n into at most 2 distinct positive triangular numbers.
 * @author Gregory Morse
 */
public class A357070 extends FixedPartPartition {

  /** Construct the sequence. */
  public A357070() {
    super(0, new A000217().skip(1), 2, true, true);
  }
}
