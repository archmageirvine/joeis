package irvine.oeis.a170;

import irvine.oeis.gf.DilatedEulerProductSequence;

/**
 * A170925 G.f.: eta(q)*eta(q^2)*eta(q^4)*eta(q^8)*eta(q^16)*eta(q^32)*..., where eta(q) = Product((1-q^m), m=1..oo).
 * @author Gregory Morse
 */
public class A170925 extends DilatedEulerProductSequence {

  /** Construct the sequence. */
  public A170925() {
    super(0, 2);
  }
}
