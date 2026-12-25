package irvine.oeis.a321;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A321624 The Riordan square of the Lucas numbers, triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A321624 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A321624() {
    super("1+x*(1+2*x)/(1-x-x^2)", "((1+x*(1+2*x)/(1-x-x^2))-1)/x");
  }
}
