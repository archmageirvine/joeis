package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278363 T(n,k)=Number of nXk 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278363 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278363() {
    super(2, 1, false);
  }
}
