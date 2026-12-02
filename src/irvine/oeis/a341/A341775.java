package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000292;

/**
 * A341775 Number of partitions of n into 4 nonzero tetrahedral numbers.
 * @author Gregory Morse
 */
public class A341775 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341775() {
    super(4, new A000292().skip(1), 4, false, false);
  }
}
