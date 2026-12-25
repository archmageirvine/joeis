package irvine.oeis.a143;

import irvine.oeis.gf.DilatedEulerProductSequence;

/**
 * A143374 G.f.: eta(q)*eta(q^3)*eta(q^9)*eta(q^27)*eta(q^81)*eta(q^243)*..., where eta(q) = Product((1-q^m), m=1..oo).
 * @author Gregory Morse
 */
public class A143374 extends DilatedEulerProductSequence {

  /** Construct the sequence. */
  public A143374() {
    super(0, 3);
  }
}
