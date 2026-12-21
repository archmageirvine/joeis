package irvine.oeis.a402;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A402767 Riordan array (1/(1 - 4*x + 3*x^2)^2, x*(1 - 3*x + x^2)/(1 - 4*x + 3*x^2)).
 * @author Gregory Morse
 */
public class A402767 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A402767() {
    super("1/(1-4*x+3*x^2)^2", "(1-3*x+x^2)/(1-4*x+3*x^2)");
  }
}
