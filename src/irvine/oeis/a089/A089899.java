package irvine.oeis.a089;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaArray;

/**
 * A089899 Square array, read by antidiagonals, where the n-th row is the binomial transform of (1+x+x^2)^n, starting with n=0.
 * starting with n=0.
 * @author Gregory Morse
 */
public class A089899 extends LambdaArray {

  /** Construct the sequence. */
  public A089899() {
    super(0, 0, 0, 1, (n, k) -> BinomialTransformTerms.weighted(k, 1, j -> Integers.SINGLETON.sum(0, Math.min(n, j / 2),
        h -> Binomial.binomial(n, h).multiply(Binomial.binomial(n - h, j - 2 * h)))));
  }
}
