package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278778 T(n,k)=Number of nXk 0..1 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278778 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278778() {
    super(2, 2, true);
  }
}
