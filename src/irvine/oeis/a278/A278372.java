package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278372 T(n,k)=Number of nXk 0..2 arrays with rows and columns in lexicographic nondecreasing order but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278372 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278372() {
    super(3, 3, false);
  }
}
