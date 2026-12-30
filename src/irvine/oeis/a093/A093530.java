package irvine.oeis.a093;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.RationalLambdaSequence;

/**
 * A093530 Numerators of the average length of a line segment picked at random in the unit n-ball for odd n.
 * @author Gregory Morse
 */
public class A093530 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A093530() {
    super(1, n -> new Q(Binomial.binomial(2 * n, n).shiftLeft(2 * n).multiply(2 * n - 1), Binomial.binomial(4 * n, 2 * n).multiply(2 * n)));
  }
}
