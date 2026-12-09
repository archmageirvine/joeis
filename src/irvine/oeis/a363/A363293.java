package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A363293 G.f. A(x) satisfies: A(x) = x * exp( A(x)^2/x - A(-x^2)^2/(2*x^2) + A(x^3)^2/(3*x^3) - A(-x^4)^2/(4*x^4) + ... ).
 * + ... ).
 * @author Gregory Morse
 */
public class A363293 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A363293() {
    super(1, 1, 2, false, Substitution.EVEN_NEGATIVE, k -> (k & 1) == 0 ? Z.NEG_ONE : Z.ONE);
  }
}
