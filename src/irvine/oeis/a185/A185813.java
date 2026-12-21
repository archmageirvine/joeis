package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185813 Riordan array (A000045(x), x*A005043(x)).
 * @author Gregory Morse
 */
public class A185813 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185813() {
    super("(x/(1-x-x^2))", "(2/(1+x+sqrt(1-2*x-3*x^2)))");
  }
}
