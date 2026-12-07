package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000292;

/**
 * A341793 Number of partitions of n into 10 nonzero tetrahedral numbers.
 * @author Gregory Morse
 */
public class A341793 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341793() {
    super(10, new A000292().skip(1), 10, false, false);
  }
}
