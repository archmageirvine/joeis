package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;

/**
 * A188902 Numerator of the base n logarithm of the product of the divisors of n.
 * @author Gregory Morse
 */
public class A188902 extends LambdaSequence {

  /** Construct the sequence. */
  public A188902() {
    super(2, n -> new Q(Functions.SIGMA0.z(n), 2).num());
  }
}
