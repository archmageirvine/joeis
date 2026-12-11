package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A341155 Number of partitions of n into 2 distinct nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A341155 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341155() {
    super(3, new A002113().skip(1), 2, true, false);
  }
}
