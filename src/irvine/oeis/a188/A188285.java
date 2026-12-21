package irvine.oeis.a188;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A188285 Riordan matrix ( (1-2x)/(1-2x-x^2), (x-2x^2)/(1-2x-x^2) ).
 * @author Gregory Morse
 */
public class A188285 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A188285() {
    super("(1-2*x)/(1-2*x-x^2)", "(1-2*x)/(1-2*x-x^2)");
  }
}
