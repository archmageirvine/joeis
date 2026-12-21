package irvine.oeis.a247;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A247364 Riordan array (f(x), (f(x)-1)/f(x)) where f(x) = (1 + x - sqrt(1 - 2x - 3x^2))/(2*x).
 * @author Gregory Morse
 */
public class A247364 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A247364() {
    super("1+x*(2/(1-x+sqrt(1-2*x-3*x^2)))", "(2/(1-x+sqrt(1-2*x-3*x^2)))/(1+x*(2/(1-x+sqrt(1-2*x-3*x^2))))");
  }
}
