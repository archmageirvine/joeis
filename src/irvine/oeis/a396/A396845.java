package irvine.oeis.a396;

import irvine.oeis.gf.QuadraticReversion;

/**
 * A396845 G.f. A(x) satisfies A( x*A(x) - 5*x*A(x)^2 ) = x^2.
 * @author Gregory Morse
 */
public class A396845 extends QuadraticReversion {

  /** Construct the sequence. */
  public A396845() {
    super(5);
  }
}
