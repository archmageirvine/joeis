package irvine.oeis.a398;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A398973 Riordan array (1/(1 - 3*x + x^2)^2, x*(1 - 2*x)/(1 - 3*x + x^2)).
 * @author Gregory Morse
 */
public class A398973 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A398973() {
    super("1/(1-3*x+x^2)^2", "(1-2*x)/(1-3*x+x^2)");
  }
}
