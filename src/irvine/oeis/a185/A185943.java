package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185943 Riordan array ((1/(1-x))^m, x*A000108(x)), m = 2.
 * @author Gregory Morse
 */
public class A185943 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185943() {
    super("1/(1-x)^2", "(2/(1+sqrt(1-4*x)))");
  }
}
