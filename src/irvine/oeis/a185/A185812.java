package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185812 Riordan array ( 1/(1-x), x*A005043(x) ).
 * @author Gregory Morse
 */
public class A185812 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185812() {
    super("1/(1-x)", "(2/(1+x+sqrt(1-2*x-3*x^2)))");
  }
}
