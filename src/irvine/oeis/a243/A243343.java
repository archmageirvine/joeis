package irvine.oeis.a243;

import java.util.ArrayList;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A243343 a(1)=1; thereafter, if n is the k-th squarefree number (i.e., n = A005117(k)), a(n) = 1 + (2*a(k-1)); otherwise, when n is k-th nonsquarefree number (i.e., n = A013929(k)), a(n) = 2*a(k).
 * @author Gregory Morse
 */
public class A243343 extends Sequence1 {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private int mSquarefree = 0;

  protected Z value(final Z parent, final boolean squarefree) {
    return parent.multiply2().add(squarefree ? 1 : 0);
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    if (n == 0) {
      mTerms.add(Z.ONE);
    } else {
      final boolean squarefree = Predicates.SQUARE_FREE.is(n + 1);
      final int k = squarefree ? ++mSquarefree : n - mSquarefree;
      mTerms.add(value(mTerms.get(k - 1), squarefree));
    }
    return mTerms.get(n);
  }
}
