package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a074.A074664;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A152432 Triangle read by rows, inverse binomial transform of A152431.
 * @author Gregory Morse
 */
public class A152432 extends LambdaTriangle {

  /** Construct the sequence. */
  public A152432() {
    this(MemorySequence.cachedSequence(new A074664()));
  }

  private A152432(final MemorySequence model) {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, -1, j -> j < k ? Z.ZERO : model.a(j - k)).multiply(Functions.BELL.z(k)));
  }
}
