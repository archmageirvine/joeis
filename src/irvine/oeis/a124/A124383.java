package irvine.oeis.a124;

import irvine.math.z.Z;

/**
 * A124383 O.g.f.: A(x) = Sum_{n&gt;=0} x^n*Product_{k=0..n} (1 + k*x)^2.
 * @author Gregory Morse
 */
public class A124383 extends A124380 {

  /** Construct the sequence. */
  public A124383() {
    super(Z::valueOf, 2);
  }
}
