package irvine.oeis.a395;

import irvine.math.z.Binomial;
import irvine.oeis.RationalLambdaSequence;

/**
 * A395211 Numerator of the probability that the unique (n-1)-sphere passing through n+1 points, selected independently and uniformly at random in an n-ball, is entirely contained within that n-ball, divided by Pi^2 if n is odd.
 * @author Gregory Morse
 */
public class A395211 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A395211() {
    // By duplication, removing Pi^(n-1) for odd n as in the formula and examples.
    super(2, n -> A395207.ratio(n).multiply(n).pow(n).multiply(A395207.ratio(n * n + 1)).divide(Binomial.binomial(n * n + n, n)));
  }
}
