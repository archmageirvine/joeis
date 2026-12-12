package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341157 Number of partitions of n into 4 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341157 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341157() {
    super(10, new A002113().skip(1), 4, true, false);
  }
}
