package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a000.A000040;

/**
 * A347552 Number of partitions of n into at most 2 prime parts.
 * @author Gregory Morse
 */
public class A347552 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347552() {
    super(0, new A000040(), 2, false, true);
  }
}
