package irvine.oeis.a321;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A321621 The Riordan square of the Motzkin numbers, triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A321621 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A321621() {
    super("(2/(1-x+sqrt(1-2*x-3*x^2)))", "(((2/(1-x+sqrt(1-2*x-3*x^2))))-1)/x");
  }
}
