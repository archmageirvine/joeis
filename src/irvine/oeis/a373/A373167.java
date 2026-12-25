package irvine.oeis.a373;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A373167 Triangle read by rows: the exponential almost-Riordan array ( 1/(1-x) | exp(x^2), 2*x ).
 * @author Gregory Morse
 */
public class A373167 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A373167() {
    super(0, "1/(1-x)", "exp(x^2)", "2*x");
  }
}
