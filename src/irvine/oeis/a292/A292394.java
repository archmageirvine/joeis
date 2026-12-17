package irvine.oeis.a292;

import irvine.oeis.gf.ImplicitPowerSubstitution;

/**
 * A292394 G.f. A(x) satisfies: [x^n] A( x/A(x)^(n^2) ) = 0 for n&gt;1.
 * @author Gregory Morse
 */
public class A292394 extends ImplicitPowerSubstitution {

  /** Construct the sequence. */
  public A292394() {
    super(n -> n * n);
  }
}
