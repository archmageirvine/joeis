package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000292;

/**
 * A341792 Number of partitions of n into 9 nonzero tetrahedral numbers.
 * @author Gregory Morse
 */
public class A341792 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341792() {
    super(9, new A000292().skip(1), 9, false, false);
  }
}
