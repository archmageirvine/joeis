package irvine.oeis.a185;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A185690 Exponential Riordan array (1,sin(x)).
 * @author Gregory Morse
 */
public class A185690 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A185690() {
    super(1, 1, "1", "sin(x)");
  }
}
