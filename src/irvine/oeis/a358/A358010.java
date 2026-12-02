package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000040;

/**
 * A358010 Number of partitions of n into at most 5 distinct prime parts.
 * @author Gregory Morse
 */
public class A358010 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358010() {
    super(0, new A000040(), 5, true, true);
  }
}
