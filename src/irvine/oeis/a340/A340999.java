package irvine.oeis.a340;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000290;

/**
 * A340999 Number of partitions of n into 8 distinct nonzero squares.
 * @author Gregory Morse
 */
public class A340999 extends FixedPartPartition {

  /** Construct the sequence. */
  public A340999() {
    super(204, new A000290().skip(1), 8, true, false);
  }
}
