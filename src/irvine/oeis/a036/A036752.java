package irvine.oeis.a036;

import irvine.oeis.DistinctSquareSuffixes;

/**
 * A036752 Number of strings of n distinct digits from 1-9 that are the last n digits of a square in base 8.
 * @author Georg Fischer
 */
public class A036752 extends DistinctSquareSuffixes {

  /** Construct the sequence. */
  public A036752() {
    super(8, true);
  }
}
