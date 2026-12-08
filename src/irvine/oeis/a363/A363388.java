package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A363388 G.f. A(x) satisfies: A(x) = x + x^2 * exp( Sum_{k&gt;=1} (-1)^(k+1) * A(x^k)^2 / (k*x^k) ).
 * @author Gregory Morse
 */
public class A363388 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A363388() {
    super(1, 1, 2, true, Substitution.IDENTITY, k -> (k & 1) == 0 ? Z.NEG_ONE : Z.ONE);
  }
}
