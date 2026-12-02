package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A347628 Number of partitions of n into at most 6 triangular numbers.
 * @author Gregory Morse
 */
public class A347628 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347628() {
    super(0, new A000217().skip(1), 6, false, true);
  }
}
