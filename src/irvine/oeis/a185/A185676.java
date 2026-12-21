package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185676 Riordan array (((1+x)/(1-x-x^2))^m, x*A000108(x)), m=2.
 * @author Gregory Morse
 */
public class A185676 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185676() {
    super("((1+x)/(1-x-x^2))^2", "(2/(1+sqrt(1-4*x)))");
  }
}
