package irvine.oeis.a089;

import irvine.math.z.Binomial;
import irvine.oeis.transform.HyperbinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A089463 Triangle, read by rows, of coefficients for the third iteration of the hyperbinomial transform.
 * @author Gregory Morse
 */
public class A089463 extends LambdaTriangle {

  /** Construct the sequence. */
  public A089463() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(HyperbinomialTransformTerms.kernel(n - k, 3)));
  }
}
