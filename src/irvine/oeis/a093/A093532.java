package irvine.oeis.a093;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A093532 Numerators of the average length of a line segment picked at random in the unit n-ball for even n.
 * @author Gregory Morse
 */
public class A093532 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A093532() {
    super(1, n -> new Q(Z.ONE.shiftLeft(6 * n + 3).multiply(2 * n),
      Binomial.binomial(2 * n, n).multiply(Binomial.binomial(4 * n + 2, 2 * n + 1)).multiply(2 * n + 1).multiply(2 * n + 1)));
  }
}
