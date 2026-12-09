package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.a026.A026300;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A330140 Triangle read by rows: binomial transform of a signed variant of triangle A026300 with alternating signs in each column.
 * in each column.
 * @author Gregory Morse
 */
public class A330140 extends LambdaTriangle {

  /** Construct the sequence. */
  public A330140() {
    this(MemorySequence.cachedSequence(new A026300()));
  }

  private A330140(final MemorySequence model) {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, -1, j -> j < k ? Z.ZERO : model.a(j * (j + 1) / 2 + k)).multiply(((n - k) & 1) == 0 ? 1 : -1));
  }
}
