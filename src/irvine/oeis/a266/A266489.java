package irvine.oeis.a266;

import irvine.oeis.gf.ImplicitPowerSubstitution;

/**
 * A266489 G.f. A(x) satisfies: [x^n] A( x/A(x)^n ) = 0 for n&gt;1.
 * @author Gregory Morse
 */
public class A266489 extends ImplicitPowerSubstitution {

  /** Construct the sequence. */
  public A266489() {
    super(n -> n);
  }
}
