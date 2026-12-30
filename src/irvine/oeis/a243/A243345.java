package irvine.oeis.a243;

import irvine.math.z.Z;

/**
 * A243345 a(1)=1; thereafter, if n is k-th squarefree number [i.e., n = A005117(k)], a(n) = 2*a(k-1); otherwise, when n is k-th nonsquarefree number [i.e., n = A013929(k)], a(n) = 2*a(k)+1.
 * @author Gregory Morse
 */
public class A243345 extends A243343 {

  @Override
  protected Z value(final Z parent, final boolean squarefree) {
    return parent.multiply2().add(squarefree ? 0 : 1);
  }
}
