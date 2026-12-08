package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A363467 G.f. A(x) satisfies: A(x) = x + x^2 * exp( Sum_{k&gt;=1} (-1)^(k+1) * A(x^k)^3 / (k*x^(2*k)) ).
 * @author Gregory Morse
 */
public class A363467 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A363467() {
    super(1, 1, 3, true, Substitution.IDENTITY, k -> (k & 1) == 0 ? Z.NEG_ONE : Z.ONE);
  }
}
