package irvine.oeis.a154;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A154556 Exponential Riordan array [exp(-x), x(1+x/2)].
 * @author Gregory Morse
 */
public class A154556 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A154556() {
    super(0, "exp(-x)", "x*(1+x/2)");
  }
}
