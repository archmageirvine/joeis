package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.PermutationLookup;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003961;
import irvine.oeis.a064.A064413;

/**
 * A305293 Prime shift towards larger primes, conjugated by the EKG-permutation: a(n) = A064664(A003961(A064413(n))).
 * @author Gregory Morse
 */
public class A305293 extends Sequence1 {

  private final DirectSequence mShift;
  private final PermutationLookup mEkg = new PermutationLookup(new A064413());
  private int mN = 0;

  /**
   * Conjugate a prime shift by the EKG permutation.
   * @param shift prime shift
   */
  protected A305293(final DirectSequence shift) {
    mShift = shift;
  }

  /** Construct the sequence. */
  public A305293() {
    this(new A003961());
  }

  @Override
  public Z next() {
    return Z.valueOf(mEkg.position(mShift.a(mEkg.value(++mN)).intValueExact()));
  }
}
