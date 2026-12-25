package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185810 Riordan array ((1+x-sqrt(1-2x-3x^2))/(2x(1-x)),(1+x-sqrt(1-2x-3x^2))).
 * @author Gregory Morse
 */
public class A185810 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185810() {
    super("((1+x-sqrt(1-2*x-3*x^2))/(2*x))/(1-x)", "2*((1+x-sqrt(1-2*x-3*x^2))/(2*x))");
  }
}
