package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000040;

/**
 * A347578 Number of partitions of n into at most 4 prime parts.
 * @author Gregory Morse
 */
public class A347578 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347578() {
    super(0, new A000040(), 4, false, true);
  }
}
