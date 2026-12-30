package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005117;
import irvine.oeis.a013.A013929;

/**
 * A243347 a(1)=1, and for n&gt;1, if mu(n) = 0, a(n) = A005117(1+a(A057627(n))), otherwise, a(n) =  A013929(a(A013928(n))).
 * @author Gregory Morse
 */
public class A243347 extends A243343 {

  private final DirectSequence mFree = DirectSequence.create(1, new A005117());
  private final DirectSequence mOther = DirectSequence.create(1, new A013929());

  @Override
  protected Z value(final Z parent, final boolean squarefree) {
    return squarefree ? mOther.a(parent) : mFree.a(parent.add(1));
  }
}
