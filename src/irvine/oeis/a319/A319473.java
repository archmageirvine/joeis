package irvine.oeis.a319;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A319473 Number of partitions of n into exactly eight nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A319473 extends FixedPartPartition {

  /** Construct the sequence. */
  public A319473() {
    super(0, new A002113().skip(1), 8, false, false);
  }
}
