package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A363386 G.f. A(x) satisfies: A(x) = x + x^2 * exp( Sum_{k&gt;=1} (-1)^(k+1) * A(x^k)^2 / k ).
 * @author Gregory Morse
 */
public class A363386 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A363386() {
    super(1, 2, 2, true, Substitution.IDENTITY, k -> (k & 1) == 0 ? Z.NEG_ONE : Z.ONE);
  }
}
