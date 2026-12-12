package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341158 Number of partitions of n into 5 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341158 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341158() {
    super(15, new A002113().skip(1), 5, true, false);
  }
}
