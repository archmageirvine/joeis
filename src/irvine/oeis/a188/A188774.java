package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;

/**
 * A188774 T(n,k)=Number of nXk binary arrays without the pattern 0 1 0 vertically or horizontally.
 * @author Gregory Morse
 */
public class A188774 extends TranslatedPatternArray {

  /** Construct the sequence. */
  public A188774() {
    super(1, 1, 1, 2, 3, "010", "010", "", "", true);
  }
}
