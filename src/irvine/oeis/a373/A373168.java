package irvine.oeis.a373;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A373168 Triangle read by rows: the exponential almost-Riordan array ( exp(x/(1-x)) | 1/(1-x), x ).
 * @author Gregory Morse
 */
public class A373168 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A373168() {
    super(0, "exp(x/(1-x))", "1/(1-x)", "x");
  }
}
