package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000290;

/**
 * A341000 Number of partitions of n into 9 distinct nonzero squares.
 * @author Gregory Morse
 */
public class A341000 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341000() {
    super(285, new A000290().skip(1), 9, true, false);
  }
}
