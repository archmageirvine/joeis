package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278727 T(n,k)=Number of nXk 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A278727 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278727() {
    super(4, 0, true);
  }
}
