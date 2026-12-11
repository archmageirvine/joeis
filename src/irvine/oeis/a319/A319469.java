package irvine.oeis.a319;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A319469 Number of partitions of n into exactly four nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A319469 extends FixedPartPartition {

  /** Construct the sequence. */
  public A319469() {
    super(0, new A002113().skip(1), 4, false, false);
  }
}
