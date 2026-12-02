package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000292;

/**
 * A341778 Number of partitions of n into 7 nonzero tetrahedral numbers.
 * @author Gregory Morse
 */
public class A341778 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341778() {
    super(7, new A000292().skip(1), 7, false, false);
  }
}
