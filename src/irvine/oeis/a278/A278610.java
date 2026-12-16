package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278610 T(n,k)=Number of nXk 0..3 arrays with rows and columns in lexicographic nondecreasing order but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278610 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278610() {
    super(4, 3, false);
  }
}
