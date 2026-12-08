package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A363465 G.f. A(x) satisfies: A(x) = x + x^2 * exp( Sum_{k&gt;=1} A(x^k)^3 / (k*x^(2*k)) ).
 * @author Gregory Morse
 */
public class A363465 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A363465() {
    super(1, 1, 3, true, Substitution.IDENTITY, k -> Z.ONE);
  }
}
