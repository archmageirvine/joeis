package irvine.oeis.a246;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A246173 Triangle read by rows: T(n,k) is the number of vertex pairs at distance k of the Fibonacci cube Gamma(n) (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A246173 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A246173() {
    // Divide the distance generating function by x*z to start each row at column zero.
    super(0, "[1]",
      "[1, -2, -1, -1, 0, 0, 2, 3, 0, 0, 1, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0]");
    setOffset(1);
  }
}
