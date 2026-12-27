package irvine.oeis.a350;

import irvine.oeis.PolynomialFieldSequence;

/**
 * A350483 G.f. A(x) satisfies: A(x) = A(x^4 - x^6)/x^3.
 * @author Gregory Morse
 */
public class A350483 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A350483() {
    super(1, "[[0,1],[0,0,0,0,1,0,-1]]", ",p1,sub,x,^3,/", 3, 0, 1, 2);
  }
}
