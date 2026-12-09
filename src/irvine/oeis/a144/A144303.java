package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.transform.HyperbinomialTransformTerms;
import irvine.oeis.triangle.LambdaArray;

/**
 * A144303 Square array A(n,m), n&gt;=0, m&gt;=0, read by antidiagonals: A(n,m) = n-th number of the m-th iteration of the hyperbinomial transform on the sequence of 1's.
 * of the hyperbinomial transform on the sequence of 1's.
 * @author Gregory Morse
 */
public class A144303 extends LambdaArray {

  /** Construct the sequence. */
  public A144303() {
    super(0, (n, k) -> HyperbinomialTransformTerms.term(n, k, j -> Z.ONE));
  }
}
