package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A347625 Number of partitions of n into at most 6 prime parts (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A347625 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347625() {
    super(0, new PrependSequence(new A000040(), 1), 6, false, true);
  }
}
