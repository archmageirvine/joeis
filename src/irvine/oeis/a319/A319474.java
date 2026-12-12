package irvine.oeis.a319;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A319474 Number of partitions of n into exactly nine nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A319474 extends FixedPartPartition {

  /** Construct the sequence. */
  public A319474() {
    super(0, new A002113().skip(1), 9, false, false);
  }
}
