package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278676 T(n,k)=Number of nXk 0..1 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278676 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278676() {
    super(2, 1, true);
  }
}
