package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A191412 G.f. satisfies: A(x) = x*exp( Sum_{n&gt;=1} A(x^n/(1-x^n))/n ).
 * @author Gregory Morse
 */
public class A191412 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A191412() {
    super(1, 1, 1, false, Substitution.GEOMETRIC_WITH_FACTOR, k -> Z.ONE);
  }
}
