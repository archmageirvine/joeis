package irvine.oeis.a319;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A319472 Number of partitions of n into exactly seven nonzero decimal palindromes.
 * @author Gregory Morse
 */
public class A319472 extends FixedPartPartition {

  /** Construct the sequence. */
  public A319472() {
    super(0, new A002113().skip(1), 7, false, false);
  }
}
