package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341167 Number of partitions of n into 9 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341167 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341167() {
    super(45, new A002113().skip(1), 9, true, false);
  }
}
