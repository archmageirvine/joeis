package irvine.oeis.a194;

import irvine.oeis.gf.DilatedEulerProductSequence;

/**
 * A194087 G.f.: eta(q)*eta(q^4)*eta(q^16)*eta(q^64)*eta(q^256)*eta(q^1024)*..., where eta(q) = Product_{m=1..oo} (1 - q^m).
 * @author Gregory Morse
 */
public class A194087 extends DilatedEulerProductSequence {

  /** Construct the sequence. */
  public A194087() {
    super(0, 4);
  }
}
