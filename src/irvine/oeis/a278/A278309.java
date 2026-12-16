package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278309 T(n,k)=Number of nXk 0..2 arrays with rows and columns in lexicographic nondecreasing order but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278309 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278309() {
    super(3, 1, false);
  }
}
