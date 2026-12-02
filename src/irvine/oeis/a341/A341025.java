package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A341025 Number of partitions of n into 8 distinct nonzero triangular numbers.
 * @author Gregory Morse
 */
public class A341025 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341025() {
    super(120, new A000217().skip(1), 8, true, false);
  }
}
