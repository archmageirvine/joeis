package irvine.oeis.a342;

import irvine.oeis.triangle.RationalFunctionArray;

/**
 * A342133 Square array T(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of g.f. 1/(1 - 2*k*x + k*x^2).
 * @author Gregory Morse
 */
public class A342133 extends RationalFunctionArray {

  /** Construct the sequence. */
  public A342133() {
    super(0, 0, 0, "1/(1-2*K*x+K*x^2)");
  }
}
