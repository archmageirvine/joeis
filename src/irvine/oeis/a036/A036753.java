package irvine.oeis.a036;

import irvine.oeis.DistinctSquareSuffixes;

/**
 * A036753 Number of strings of n distinct digits from 0-9 that are the last n digits of a square in base 9.
 * @author Georg Fischer
 */
public class A036753 extends DistinctSquareSuffixes {

  /** Construct the sequence. */
  public A036753() {
    super(9, false);
  }
}
