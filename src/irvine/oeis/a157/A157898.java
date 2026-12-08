package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.a059.A059576;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A157898 Triangle read by rows: inverse binomial transform of A059576.
 * @author Gregory Morse
 */
public class A157898 extends LambdaTriangle {

  /** Construct the sequence. */
  public A157898() {
    this(MemorySequence.cachedSequence(new A059576()));
  }

  private A157898(final MemorySequence model) {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, -1, j -> j < k ? Z.ZERO : model.a(j * (j + 1) / 2 + k)));
  }
}
