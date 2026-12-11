package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341168 Number of partitions of n into 10 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341168 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341168() {
    super(56, new A002113().skip(1), 10, true, false);
  }
}
