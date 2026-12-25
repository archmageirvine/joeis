package irvine.oeis.a373;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A373173 Triangle read by rows: the exponential almost-Riordan array ( exp(exp(x)-1) | exp(x), exp(x)-1 ).
 * @author Gregory Morse
 */
public class A373173 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A373173() {
    super(0, "exp(exp(x)-1)", "exp(x)", "exp(x)-1");
  }
}
