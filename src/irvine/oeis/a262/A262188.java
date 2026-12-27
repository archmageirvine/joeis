package irvine.oeis.a262;

import irvine.oeis.base.DigitSetRows;

/**
 * A262188 Table read by rows: row n contains all distinct palindromes contained as substrings in decimal representation of n.
 * @author Gregory Morse
 */
public class A262188 extends DigitSetRows {

  /** Construct the sequence. */
  public A262188() {
    super(0, DigitSetRows::palindromes);
  }
}
