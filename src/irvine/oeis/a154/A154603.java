package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002105;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A154603 Binomial transform of reduced tangent numbers (A002105).
 * @author Gregory Morse
 */
public class A154603 extends LambdaSequence {

  /** Construct the sequence. */
  public A154603() {
    this(MemorySequence.cachedSequence(new A002105()));
  }

  private A154603(final MemorySequence model) {
    super(0, n -> BinomialTransformTerms.weighted(n, 1, k -> (k & 1) == 0 ? model.a(k / 2) : Z.ZERO));
  }
}
