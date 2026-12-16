package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278414 T(n,k)=Number of nXk 0..2 arrays with rows and columns in lexicographic nondecreasing order but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278414 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278414() {
    super(3, 2, false);
  }
}
