package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a051.A051953;
import irvine.oeis.a289.A289626;

/**
 * A290087 a(1) = 0; for n &gt; 1, a(n) = A289626(A051953(n)).
 * @author Gregory Morse
 */
public class A290087 extends Sequence1 {

  private final A051953 mCototient = new A051953();
  private final DirectSequence mClasses = DirectSequence.create(1, new A289626());

  @Override
  public Z next() {
    final Z k = mCototient.next();
    return k.isZero() ? Z.ZERO : mClasses.a(k);
  }
}
