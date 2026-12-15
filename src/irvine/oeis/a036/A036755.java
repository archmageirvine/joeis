package irvine.oeis.a036;

import irvine.oeis.DistinctSquareSuffixes;

/**
 * A036755 Number of strings of n distinct digits from 0-9 that are the last n digits of a square in base 10.
 * @author Georg Fischer
 */
public class A036755 extends DistinctSquareSuffixes {

  /** Construct the sequence. */
  public A036755() {
    super(10, false);
  }
}
