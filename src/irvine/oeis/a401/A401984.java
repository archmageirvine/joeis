package irvine.oeis.a401;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A401984 Triangle read by rows: Riordan array ( 1/(1 + 2*x + 3*x^2), x/(1 + 2*x + 3*x^2) ).
 * @author Gregory Morse
 */
public class A401984 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A401984() {
    super("1/(1+2*x+3*x^2)", "1/(1+2*x+3*x^2)");
  }
}
