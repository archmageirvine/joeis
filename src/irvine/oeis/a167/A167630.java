package irvine.oeis.a167;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A167630 Riordan array (1/(1-x),xm(x)) where m(x) is the g.f. of Motzkin numbers A001006.
 * @author Gregory Morse
 */
public class A167630 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A167630() {
    super("1/(1-x)", "(2/(1-x+sqrt(1-2*x-3*x^2)))");
  }
}
