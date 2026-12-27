package irvine.oeis.a265;

import irvine.oeis.gf.QuadraticReversion;

/**
 * A265940 G.f. A(x) satisfies: A( x*A(x) - x*A(x)^2 ) = x^2.
 * @author Gregory Morse
 */
public class A265940 extends QuadraticReversion {

  /** Construct the sequence. */
  public A265940() {
    super(1);
  }
}
