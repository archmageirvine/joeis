package irvine.oeis.a179;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A179771 Quadrisection of the fourth central column of triangle A122242, a(n) = A179770(4*n).
 * @author Gregory Morse
 */
public class A179771 extends AffineSubsequence {

  /** Construct the sequence. */
  public A179771() {
    super(1, new A179770(), 4, 0);
  }
}
