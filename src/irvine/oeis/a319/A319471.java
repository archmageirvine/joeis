package irvine.oeis.a319;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A319471 Number of partitions of n into exactly six nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A319471 extends FixedPartPartition {

  /** Construct the sequence. */
  public A319471() {
    super(0, new A002113().skip(1), 6, false, false);
  }
}
