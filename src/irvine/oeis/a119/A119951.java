package irvine.oeis.a119;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A119951 Numerators of partial sums of a convergent series with value 4, involving scaled Catalan numbers A000108.
 * @author Gregory Morse
 */
public class A119951 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A119951() {
    // The Catalan sum telescopes to 4 - binomial(2n+2,n+1) / 2^(2n-1).
    super(1, n -> Q.FOUR.subtract(new Q(Binomial.binomial(2 * n + 2, n + 1), Z.ONE.shiftLeft(2 * n - 1))));
  }
}
