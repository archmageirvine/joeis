package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A364364 For n &lt;= 3 a(n) = n. Label a(n-3), a(n-2), a(n-1) i,j,k respectively. If i,j,k are pairwise coprime a(n) is the least unused number which shares a divisor with k. Otherwise a(n) is the least unused number coprime to j.
 * @author Gregory Morse
 */
public class A364364 extends GreedyAdjacentSequence {

  private int mThird = 0;

  /** Construct the sequence. */
  public A364364() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if (n > 3) {
      final boolean pairwise = Functions.GCD.i(older, last) == 1 && Functions.GCD.l((long) older * last, mThird) == 1;
      if (pairwise ? Functions.GCD.i(last, k) == 1 : Functions.GCD.i(older, k) > 1) {
        return false;
      }
    }
    mThird = older;
    return true;
  }
}
