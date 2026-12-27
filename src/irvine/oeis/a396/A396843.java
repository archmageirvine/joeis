package irvine.oeis.a396;

import irvine.oeis.gf.QuadraticReversion;

/**
 * A396843 G.f. A(x) satisfies A( x*A(x) - 3*x*A(x)^2 ) = x^2.
 * @author Gregory Morse
 */
public class A396843 extends QuadraticReversion {

  /** Construct the sequence. */
  public A396843() {
    super(3);
  }
}
