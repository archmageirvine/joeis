package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A172194 Numerators of the inverse binomial transform of the sequence of fractions A172030(n)/A172031(n).
 * @author Gregory Morse
 */
public class A172194 extends LambdaSequence {

  /** Construct the sequence. */
  public A172194() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> Rationals.SINGLETON.sum(0, k - 1, j -> (j == 1 ? Q.HALF : Functions.BERNOULLI.q(j)).multiply(Z.ONE.shiftLeft(k - 1 - j)))).num());
  }
}
