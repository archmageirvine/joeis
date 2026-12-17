package irvine.oeis.a395;

import irvine.oeis.gf.ImplicitPowerSubstitution;

/**
 * A395833 G.f. A(x) satisfies [x^n] A( x/A(x)^(2*n-1) ) = 0 for n &gt; 1.
 * @author Gregory Morse
 */
public class A395833 extends ImplicitPowerSubstitution {

  /** Construct the sequence. */
  public A395833() {
    super(n -> 2 * n - 1);
  }
}
