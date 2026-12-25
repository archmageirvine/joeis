package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185678 Riordan array (((1+x)/(1-x-x^2))^m, x*A000108(x)), m=3.
 * @author Gregory Morse
 */
public class A185678 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185678() {
    super("((1+x)/(1-x-x^2))^3", "(2/(1+sqrt(1-4*(x))))");
  }
}
