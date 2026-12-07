package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A347627 Number of partitions of n into at most 4 triangular numbers.
 * @author Gregory Morse
 */
public class A347627 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347627() {
    super(0, new A000217().skip(1), 4, false, true);
  }
}
