package irvine.oeis.a243;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A243352 If n is k-th squarefree number [i.e., n = A005117(k)], a(n) = 2k-1; otherwise, when n is k-th nonsquarefree number [i.e., n = A013929(k)], a(n) = 2k.
 * @author Gregory Morse
 */
public class A243352 extends Sequence1 {

  private long mN = 0;
  private long mSquarefree = 0;

  @Override
  public Z next() {
    return Predicates.SQUARE_FREE.is(++mN) ? Z.valueOf(++mSquarefree).multiply2().subtract(1) : Z.valueOf(mN - mSquarefree).multiply2();
  }
}
