package irvine.oeis.a124;

import irvine.math.z.Z;

/**
 * A124384 O.g.f.: A(x) = Sum_{n&gt;=0} x^n*Product_{k=0..n} (1 + 2^k*x).
 * @author Gregory Morse
 */
public class A124384 extends A124380 {

  /** Construct the sequence. */
  public A124384() {
    super(Z.ONE::shiftLeft, 1);
  }
}
