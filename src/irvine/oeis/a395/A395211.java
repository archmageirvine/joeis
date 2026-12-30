package irvine.oeis.a395;

import irvine.math.z.Binomial;
import irvine.oeis.RationalLambdaSequence;

/**
 * A395211
 * @author Gregory Morse
 */
public class A395211 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A395211() {
    // By duplication, removing Pi^(n-1) for odd n as in the formula and examples.
    super(2, n -> A395207.ratio(n).multiply(n).pow(n).multiply(A395207.ratio(n * n + 1)).divide(Binomial.binomial(n * n + n, n)));
  }
}
