package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341166 Number of partitions of n into 8 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341166 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341166() {
    super(36, new A002113().skip(1), 8, true, false);
  }
}
