package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000040;

/**
 * A347610 Number of partitions of n into at most 6 prime parts.
 * @author Gregory Morse
 */
public class A347610 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347610() {
    super(0, new A000040(), 6, false, true);
  }
}
