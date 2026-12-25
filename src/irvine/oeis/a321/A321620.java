package irvine.oeis.a321;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A321620 The Riordan square of the Riordan numbers, triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A321620 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A321620() {
    super("1+x*((2/(1-x+sqrt(1-2*x-3*x^2)))/(1+x*(2/(1-x+sqrt(1-2*x-3*x^2)))))", "((1+x*((2/(1-x+sqrt(1-2*x-3*x^2)))/(1+x*(2/(1-x+sqrt(1-2*x-3*x^2))))))-1)/x");
  }
}
