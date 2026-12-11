package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341165 Number of partitions of n into 7 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341165 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341165() {
    super(28, new A002113().skip(1), 7, true, false);
  }
}
