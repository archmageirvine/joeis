package irvine.oeis.a116;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A116389 Riordan array (1/sqrt(1-4*x^2), (1+x)/sqrt(1-4*x^2) -1).
 * @author Gregory Morse
 */
public class A116389 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A116389() {
    super("1/sqrt(1-4*x^2)", "(1+4*x/(1+sqrt(1-4*x^2)))/sqrt(1-4*x^2)");
  }
}
