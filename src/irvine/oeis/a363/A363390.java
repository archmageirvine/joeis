package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A363390 G.f. A(x) satisfies: A(x) = x * exp(2 * Sum_{k&gt;=1} (-1)^(k+1) * A(x^k)^2 / (k*x^k) ).
 * @author Gregory Morse
 */
public class A363390 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A363390() {
    super(1, 1, 2, false, Substitution.IDENTITY, k -> Z.valueOf((k & 1) == 0 ? -2 : 2));
  }
}
