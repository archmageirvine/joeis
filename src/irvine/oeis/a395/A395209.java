package irvine.oeis.a395;

import irvine.oeis.RationalLambdaSequence;

/**
 * A395209 Numerator of the probability that the unique sphere passing through four points, selected independently and uniformly at random in an n-ball, is entirely contained within that n-ball, divided by Pi^2 if n is odd.
 * @author Gregory Morse
 */
public class A395209 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A395209() {
    super(3, n -> A395207.circle(n).multiply(3 * n - 1).multiply(n - 2).multiply(2 * n + 1)
      .divide(2 * (2 * n - 1)).divide(n - 1).divide(3 * n + 2));
  }
}
