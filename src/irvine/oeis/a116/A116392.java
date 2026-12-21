package irvine.oeis.a116;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A116392 Riordan array (1/sqrt(1-2*x-3*x^2), 1/sqrt(1-2*x-3*x^2) -1).
 * @author Gregory Morse
 */
public class A116392 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A116392() {
    super("1/sqrt(1-2*x-3*x^2)", "(2+3*x)/((1+sqrt(1-2*x-3*x^2))*sqrt(1-2*x-3*x^2))");
  }
}
