package irvine.oeis.a120;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A120616 Generalized Riordan array (1/sqrt(1+4x^2),(1-sqrt(1+4x^2))/(2x)).
 * @author Gregory Morse
 */
public class A120616 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A120616() {
    super("1/sqrt(1+4*x^2)", "-2/(1+sqrt(1+4*x^2))");
  }
}
