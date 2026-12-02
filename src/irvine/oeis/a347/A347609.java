package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000040;

/**
 * A347609 Number of partitions of n into at most 5 prime parts.
 * @author Gregory Morse
 */
public class A347609 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347609() {
    super(0, new A000040(), 5, false, true);
  }
}
