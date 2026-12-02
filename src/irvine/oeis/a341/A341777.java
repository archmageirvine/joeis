package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000292;

/**
 * A341777 Number of partitions of n into 6 nonzero tetrahedral numbers.
 * @author Gregory Morse
 */
public class A341777 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341777() {
    super(6, new A000292().skip(1), 6, false, false);
  }
}
