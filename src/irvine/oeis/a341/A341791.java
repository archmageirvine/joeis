package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000292;

/**
 * A341791 Number of partitions of n into 8 nonzero tetrahedral numbers.
 * @author Gregory Morse
 */
public class A341791 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341791() {
    super(8, new A000292().skip(1), 8, false, false);
  }
}
