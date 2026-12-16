package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278807 T(n,k)=Number of nXk 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A278807 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278807() {
    super(3, 0, true);
  }
}
