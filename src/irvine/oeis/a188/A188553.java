package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;

/**
 * A188553 T(n,k) = Number of n X k binary arrays without the pattern 0 1 diagonally, vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188553 extends TranslatedPatternArray {

  /** Construct the sequence. */
  public A188553() {
    super(1, 1, 1, 2, 2, "01", "01", "01", "01", true);
  }
}
