package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278798 T(n,k)=Number of nXk 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278798 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278798() {
    super(4, 2, true);
  }
}
