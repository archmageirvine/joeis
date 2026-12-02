package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000292;

/**
 * A341774 Number of partitions of n into 3 nonzero tetrahedral numbers.
 * @author Gregory Morse
 */
public class A341774 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341774() {
    super(3, new A000292().skip(1), 3, false, false);
  }
}
