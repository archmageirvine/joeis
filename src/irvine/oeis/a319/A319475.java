package irvine.oeis.a319;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A319475 Number of partitions of n into exactly ten nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A319475 extends FixedPartPartition {

  /** Construct the sequence. */
  public A319475() {
    super(0, new A002113().skip(1), 10, false, false);
  }
}
