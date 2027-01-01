package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;

/**
 * Symmetric triangles combining c(n) with the sum or product of c(k) and c(n-k).
 * @author Gregory Morse
 */
public class SymmetricSequenceTriangle extends Triangle {

  /** Rounded quotient, with ties to even. */
  protected static final BiFunction<Z, Z, Z> ROUND = (a, b) -> new Q(a, b).bankersRound();

  private final DirectSequence mSeq;
  private final BiFunction<Z, Z, Z> mPair;
  private final BiFunction<Z, Z, Z> mCombine;

  /**
   * Construct a triangle from successive terms starting with c(0).
   * @param seq underlying sequence
   * @param pair operation on c(k) and c(n-k)
   * @param combine operation on c(n) and the paired value
   */
  protected SymmetricSequenceTriangle(final Sequence seq, final BiFunction<Z, Z, Z> pair, final BiFunction<Z, Z, Z> combine) {
    mSeq = DirectSequence.forceCreate(0, seq);
    mPair = pair;
    mCombine = combine;
    hasRAM(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mCombine.apply(mSeq.a(n), mPair.apply(mSeq.a(k), mSeq.a(n - k)));
  }
}
