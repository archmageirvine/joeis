package irvine.oeis.a036;

import irvine.oeis.DistinctSquareSuffixes;

/**
 * A036749 Number of strings of n distinct digits from 0-9 that are the last n digits of a square in base 7.
 * @author Georg Fischer
 */
public class A036749 extends DistinctSquareSuffixes {

  /** Construct the sequence. */
  public A036749() {
    super(7, false);
  }
}
