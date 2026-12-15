package irvine.oeis.a036;

import irvine.oeis.DistinctSquareSuffixes;

/**
 * A036756 Number of strings of n distinct digits from 1-9 that are the last n digits of a square in base 10.
 * @author Georg Fischer
 */
public class A036756 extends DistinctSquareSuffixes {

  /** Construct the sequence. */
  public A036756() {
    super(10, true);
  }
}
