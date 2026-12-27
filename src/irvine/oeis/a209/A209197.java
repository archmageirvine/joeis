package irvine.oeis.a209;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartialSumSequence;

/**
 * A209197 Column 1 of triangle A209196.
 * @author Gregory Morse
 */
public class A209197 extends PartialSumSequence {

  /** Construct the sequence. */
  public A209197() {
    // Column zero is 1/(1-x), so column one is the partial sum of
    // binomial(n*n,n)/n = binomial(n*n-1,n-1).
    super(1, new LambdaSequence(1, n -> Binomial.binomial(Math.multiplyExact(n, n) - 1, n - 1)));
  }
}
