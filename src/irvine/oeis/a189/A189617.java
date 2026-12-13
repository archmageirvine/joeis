package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;

/**
 * A189617 T(n,k)=Number of nXk binary arrays without the pattern 0 1 0 diagonally, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189617 extends TranslatedPatternArray {

  /** Construct the sequence. */
  public A189617() {
    super(1, 1, 1, 2, 3, "010", "", "010", "010", true);
  }
}
