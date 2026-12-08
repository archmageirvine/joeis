package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.a050.A050166;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A329959 Binomial transform of a signed variant of triangle A050166.
 * @author Gregory Morse
 */
public class A329959 extends LambdaTriangle {

  /** Construct the sequence. */
  public A329959() {
    this(MemorySequence.cachedSequence(new A050166()));
  }

  private A329959(final MemorySequence model) {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, -1, j -> j < k ? Z.ZERO : model.a(j * (j + 1) / 2 + k)).multiply(((n - k) & 1) == 0 ? 1 : -1));
  }
}
