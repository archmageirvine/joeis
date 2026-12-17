package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitPowerSubstitution;

/**
 * A300283 G.f. A(x) satisfies: [x^n] A( x/A(x)^(n+1) ) = 0 for n&gt;1.
 * @author Gregory Morse
 */
public class A300283 extends ImplicitPowerSubstitution {

  /** Construct the sequence. */
  public A300283() {
    super(n -> n + 1);
  }
}
