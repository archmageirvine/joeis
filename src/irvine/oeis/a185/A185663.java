package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185663 Riordan array (A000045(x)^m, x*A000108(x)), m = 2.
 * @author Gregory Morse
 */
public class A185663 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185663() {
    super("(x/(1-x-x^2))^2", "(2/(1+sqrt(1-4*x)))");
  }
}
