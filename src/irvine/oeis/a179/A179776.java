package irvine.oeis.a179;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A179776 Quadrisection of the fourth central column of triangle A122245, a(n) = A179775((4*n)-2).
 * @author Gregory Morse
 */
public class A179776 extends AffineSubsequence {

  /** Construct the sequence. */
  public A179776() {
    super(1, new A179775(), 4, -2);
  }
}
