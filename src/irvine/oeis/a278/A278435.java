package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278435 T(n,k)=Number of nXk 0..3 arrays with rows and columns in lexicographic nondecreasing order but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278435 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278435() {
    super(4, 1, false);
  }
}
