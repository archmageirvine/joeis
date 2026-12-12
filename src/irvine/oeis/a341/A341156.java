package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341156 Number of partitions of n into 3 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341156 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341156() {
    super(6, new A002113().skip(1), 3, true, false);
  }
}
