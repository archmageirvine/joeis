package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A363468 G.f. A(x) satisfies: A(x) = x + x^2 * exp( Sum_{k&gt;=1} (-1)^(k+1) * A(x^k)^4 / (k*x^(3*k)) ).
 * @author Gregory Morse
 */
public class A363468 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A363468() {
    super(1, 1, 4, true, Substitution.IDENTITY, k -> (k & 1) == 0 ? Z.NEG_ONE : Z.ONE);
  }
}
