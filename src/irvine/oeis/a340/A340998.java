package irvine.oeis.a340;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000290;

/**
 * A340998 Number of partitions of n into 7 distinct nonzero squares.
 * @author Gregory Morse
 */
public class A340998 extends FixedPartPartition {

  /** Construct the sequence. */
  public A340998() {
    super(140, new A000290().skip(1), 7, true, false);
  }
}
