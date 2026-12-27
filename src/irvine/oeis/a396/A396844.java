package irvine.oeis.a396;

import irvine.oeis.gf.QuadraticReversion;

/**
 * A396844 G.f. A(x) satisfies A( x*A(x) - 4*x*A(x)^2 ) = x^2.
 * @author Gregory Morse
 */
public class A396844 extends QuadraticReversion {

  /** Construct the sequence. */
  public A396844() {
    super(4);
  }
}
