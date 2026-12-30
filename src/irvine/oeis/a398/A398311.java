package irvine.oeis.a398;

import irvine.oeis.a392.A392468;

/**
 * A398311 G.f. A(x) satisfies: A(x) = 1 + x * A(x/(1 - 2*x)^2) / (1 - x).
 * @author Gregory Morse
 */
public class A398311 extends A392468 {

  /** Construct the sequence. */
  public A398311() {
    super(1, 1);
  }
}
