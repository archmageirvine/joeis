package irvine.oeis.a099;

import irvine.oeis.LambdaSequence;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A099886 XOR binomial transform of A099885.
 * @author Gregory Morse
 */
public class A099886 extends LambdaSequence {

  /** Construct the sequence. */
  public A099886() {
    this(MemorySequence.cachedSequence(new A099885()));
  }

  private A099886(final MemorySequence model) {
    super(0, n -> BinomialTransformTerms.parity(n, Parity.XOR, model::a));
  }
}
