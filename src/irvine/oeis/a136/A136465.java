package irvine.oeis.a136;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A136465 Row 0 of square array A136462: a(n) = C(2^(n-1), n) for n&gt;=0.
 * @author Gregory Morse
 */
public class A136465 extends LambdaSequence {

  /** Construct the sequence. */
  public A136465() {
    super(0, n -> n == 0 ? Z.ONE : Binomial.binomial(Z.ONE.shiftLeft(n - 1), n));
  }
}
