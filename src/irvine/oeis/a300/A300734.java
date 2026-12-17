package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitPowerSubstitution;

/**
 * A300734 G.f. A(x) satisfies: [x^n] A( x/A(x)^(2*n^2) ) = 0 for n&gt;1.
 * @author Gregory Morse
 */
public class A300734 extends ImplicitPowerSubstitution {

  /** Construct the sequence. */
  public A300734() {
    super(n -> 2 * n * n);
  }
}
