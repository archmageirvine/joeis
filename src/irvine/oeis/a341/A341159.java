package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341159 Number of partitions of n into 6 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341159 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341159() {
    super(21, new A002113().skip(1), 6, true, false);
  }
}
