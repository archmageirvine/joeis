package irvine.oeis.a238;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a198.A198631;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A238398 Numerators of inverse binomial transform of A198631(n)/A006519(n+1) with -1 instead of A198631(1)=1.
 * @author Gregory Morse
 */
public class A238398 extends LambdaSequence {

  /** Construct the sequence. */
  public A238398() {
    this(MemorySequence.cachedSequence(new A198631()));
  }

  private A238398(final MemorySequence model) {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> new Q(k == 1 ? Z.NEG_ONE : model.a(k), Z.valueOf(Long.lowestOneBit(k + 1)))).num());
  }
}
