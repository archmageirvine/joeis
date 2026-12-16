package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278734 T(n,k)=Number of nXk 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278734 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278734() {
    super(4, 1, true);
  }
}
