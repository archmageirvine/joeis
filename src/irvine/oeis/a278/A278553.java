package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278553 T(n,k)=Number of nXk 0..3 arrays with rows and columns in lexicographic nondecreasing order but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278553 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278553() {
    super(4, 2, false);
  }
}
