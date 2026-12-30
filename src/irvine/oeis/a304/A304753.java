package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064413;
import irvine.oeis.a064.A064664;

/**
 * A304753 Permutation of natural numbers: a(1) = 1; a(n) = A064413(1+A064664(n-1)).
 * @author Gregory Morse
 */
public class A304753 extends Sequence1 {

  private final DirectSequence mEkg = DirectSequence.create(new A064413());
  private final A064664 mInverse = new A064664();
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return mEkg.a(mInverse.next().add(1));
  }
}
