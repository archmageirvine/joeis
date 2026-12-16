package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278634 T(n,k)=Number of nXk 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278634 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278634() {
    super(3, 2, true);
  }
}
