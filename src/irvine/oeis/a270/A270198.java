package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a054.A054429;
import irvine.oeis.a055.A055938;

/**
 * A270198 a(n) = A054429(A055938(A054429(n))).
 * @author Gregory Morse
 */
public class A270198 extends Sequence1 {

  private final A054429 mReverse = new A054429();
  private final DirectSequence mComplement = DirectSequence.create(1, new A055938());
  private long mN = 0;

  @Override
  public Z next() {
    return mReverse.a(mComplement.a(mReverse.a(++mN)));
  }
}
