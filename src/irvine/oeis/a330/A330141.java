package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A330141 Triangle read by rows: binomial transform of triangle A330140.
 * @author Gregory Morse
 */
public class A330141 extends LambdaTriangle {

  /** Construct the sequence. */
  public A330141() {
    this(MemorySequence.cachedSequence(new A330140()));
  }

  private A330141(final MemorySequence model) {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, 1, j -> j < k ? Z.ZERO : model.a(j * (j + 1) / 2 + k)));
  }
}
