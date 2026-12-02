package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000217;

/**
 * A341023 Number of partitions of n into 6 distinct nonzero triangular numbers.
 * @author Gregory Morse
 */
public class A341023 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341023() {
    super(56, new A000217().skip(1), 6, true, false);
  }
}
