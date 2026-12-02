package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A341024 Number of partitions of n into 7 distinct nonzero triangular numbers.
 * @author Gregory Morse
 */
public class A341024 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341024() {
    super(84, new A000217().skip(1), 7, true, false);
  }
}
