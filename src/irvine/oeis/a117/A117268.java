package irvine.oeis.a117;

import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A117268 Triangle, binomial transform of the tribonacci sequence.
 * @author Gregory Morse
 */
public class A117268 extends LambdaTriangle {

  /** Construct the sequence. */
  public A117268() {
    this(MemorySequence.cachedSequence(new A117189()));
  }

  private A117268(final MemorySequence model) {
    super(1, (n, k) -> BinomialTransformTerms.weighted(n - k, -1, j -> model.a(j + Math.max(0, k - 1))));
  }
}
