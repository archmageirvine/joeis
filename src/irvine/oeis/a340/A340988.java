package irvine.oeis.a340;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000290;

/**
 * A340988 Number of partitions of n into 6 distinct nonzero squares.
 * @author Gregory Morse
 */
public class A340988 extends FixedPartPartition {

  /** Construct the sequence. */
  public A340988() {
    super(91, new A000290().skip(1), 6, true, false);
  }
}
