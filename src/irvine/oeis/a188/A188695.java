package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;

/**
 * A188695 T(n,k)=Number of nXk binary arrays without the pattern 0 1 0 diagonally, vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188695 extends TranslatedPatternArray {

  /** Construct the sequence. */
  public A188695() {
    super(1, 1, 1, 2, 3, "010", "010", "010", "010", true);
  }
}
