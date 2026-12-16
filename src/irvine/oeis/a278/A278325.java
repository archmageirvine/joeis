package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;

/**
 * A278325 T(n,k)=Number of nXk 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278325 extends LexicographicMistakeArray {

  /** Construct the sequence. */
  public A278325() {
    super(2, 2, false);
  }
}
