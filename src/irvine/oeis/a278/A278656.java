package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278656 T(n,k)=Number of nXk 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278656 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278656() {
    super(3, 3, true);
  }
}
