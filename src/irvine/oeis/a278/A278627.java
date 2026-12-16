package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278627 T(n,k)=Number of nXk 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278627 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278627() {
    super(3, 1, true);
  }
}
