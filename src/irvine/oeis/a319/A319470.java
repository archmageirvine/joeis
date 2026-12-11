package irvine.oeis.a319;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A319470 Number of partitions of n into exactly five nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A319470 extends FixedPartPartition {

  /** Construct the sequence. */
  public A319470() {
    super(0, new A002113().skip(1), 5, false, false);
  }
}
