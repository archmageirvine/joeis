package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000292;

/**
 * A341776 Number of partitions of n into 5 nonzero tetrahedral numbers.
 * @author Gregory Morse
 */
public class A341776 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341776() {
    super(5, new A000292().skip(1), 5, false, false);
  }
}
