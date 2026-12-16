package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278896 T(n,k)=Number of nXk 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278896 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278896() {
    super(4, 3, true);
  }
}
