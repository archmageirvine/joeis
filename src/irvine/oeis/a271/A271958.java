package irvine.oeis.a271;

import irvine.oeis.gf.QuadraticReversion;

/**
 * A271958 G.f. A(x) satisfies: A( x*A(x) - 2*x*A(x)^2 ) = x^2.
 * @author Gregory Morse
 */
public class A271958 extends QuadraticReversion {

  /** Construct the sequence. */
  public A271958() {
    super(2);
  }
}
