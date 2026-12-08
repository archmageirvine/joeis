package irvine.oeis.a252;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.HyperbinomialTransformTerms;

/**
 * A252766 a(n) = n-th number of the n-th iteration of the hyperbinomial transform on the sequence of 1's.
 * @author Gregory Morse
 */
public class A252766 extends LambdaSequence {

  /** Construct the sequence. */
  public A252766() {
    super(0, n -> HyperbinomialTransformTerms.term(n, n, j -> Z.ONE));
  }
}
