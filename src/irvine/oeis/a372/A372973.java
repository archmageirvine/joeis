package irvine.oeis.a372;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A372973 Triangle read by rows: the exponential almost-Riordan array ( 1/(1-x) | 1/(1-x), log(1/(1-x)) ).
 * @author Gregory Morse
 */
public class A372973 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A372973() {
    super(0, "1/(1-x)", "1/(1-x)", "log(1/(1-x))");
  }
}
