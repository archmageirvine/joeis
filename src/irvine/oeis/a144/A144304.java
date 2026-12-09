package irvine.oeis.a144;

import irvine.oeis.a001.A001858;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.HyperbinomialTransformTerms;
import irvine.oeis.triangle.LambdaArray;

/**
 * A144304 Square array A(n,m), n&gt;=0, m&gt;=0, read by antidiagonals: A(n,m) = n-th number of the m-th iteration of the hyperbinomial transform on sequence A001858.
 * of the hyperbinomial transform on sequence A001858.
 * @author Gregory Morse
 */
public class A144304 extends LambdaArray {

  /** Construct the sequence. */
  public A144304() {
    this(MemorySequence.cachedSequence(new A001858()));
  }

  private A144304(final MemorySequence model) {
    super(0, (n, k) -> HyperbinomialTransformTerms.term(n, k, model::a));
  }
}
