package irvine.oeis.a093;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A093585 Numerators of even raw moments in the distribution of a triangle picked at random from points on the circumference of a unit circle.
 * @author Gregory Morse
 */
public class A093585 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A093585() {
    // The constant term of the three sine powers reduces by Dixon's identity.
    super(0, n -> new Q(Binomial.binomial(3 * n, n).multiply(Binomial.binomial(2 * n, n)), Z.ONE.shiftLeft(4 * n)));
  }
}
