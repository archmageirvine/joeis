package irvine.oeis.a373;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A373164 Triangle read by rows: the exponential almost-Riordan array ( 1 | 2 - exp(x), x ).
 * @author Gregory Morse
 */
public class A373164 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A373164() {
    super(0, "1", "2-exp(x)", "x");
  }
}
