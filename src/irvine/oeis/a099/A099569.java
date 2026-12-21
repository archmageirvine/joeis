package irvine.oeis.a099;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A099569 Riordan array (((1+x)^2 - x^3)/(1+x)^3, 1/(1+x)).
 * @author Gregory Morse
 */
public class A099569 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A099569() {
    super("((1+x)^2-x^3)/(1+x)^3", "1/(1+x)");
  }
}
