package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A176618 The numerator of the n-th term of the inverse binomial transform of the sequence 0, 1, 0, B_2, B_3, B_4, ..., where B_i is the Bernoulli number.
 * ..., where B_i is the Bernoulli number.
 * @author Gregory Morse
 */
public class A176618 extends LambdaSequence {

  /** Construct the sequence. */
  public A176618() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> k == 0 || k == 2 ? Q.ZERO : Functions.BERNOULLI.q(k - 1)).num());
  }
}
