package irvine.oeis.a281;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a198.A198631;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A281825 Numerators of the binomial transform of A198631(n)/A006519(n+1) with A198631(1) = -1 instead of 1.
 * @author Gregory Morse
 */
public class A281825 extends LambdaSequence {

  /** Construct the sequence. */
  public A281825() {
    this(MemorySequence.cachedSequence(new A198631()));
  }

  private A281825(final MemorySequence model) {
    super(0, n -> BinomialTransformTerms.rational(n, false, k -> new Q(k == 1 ? Z.NEG_ONE : model.a(k), Z.valueOf(Long.lowestOneBit(k + 1)))).num());
  }
}
