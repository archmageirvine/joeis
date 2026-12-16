package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278385 T(n,k)=Number of nXk 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278385 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278385() {
    super(2, 3, false);
  }
}
