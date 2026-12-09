package irvine.oeis.a252;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001858;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.HyperbinomialTransformTerms;

/**
 * A252727 a(n) = n-th number of the n-th iteration of the hyperbinomial transform on sequence A001858 (number of forests of trees on n labeled nodes).
 * forests of trees on n labeled nodes).
 * @author Gregory Morse
 */
public class A252727 extends LambdaSequence {

  /** Construct the sequence. */
  public A252727() {
    this(MemorySequence.cachedSequence(new A001858()));
  }

  private A252727(final MemorySequence model) {
    super(0, n -> HyperbinomialTransformTerms.term(n, n, model::a));
  }
}
