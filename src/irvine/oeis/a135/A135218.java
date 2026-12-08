package irvine.oeis.a135;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001286;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A135218 A007318^(-5) * A001286, 5th inverse binomial transform of the Lah numbers.
 * @author Gregory Morse
 */
public class A135218 extends LambdaSequence {

  /** Construct the sequence. */
  public A135218() {
    this(MemorySequence.cachedSequence(new A001286()));
  }

  private A135218(final MemorySequence model) {
    super(0, n -> BinomialTransformTerms.weighted(n, -5, model::a));
  }
}
