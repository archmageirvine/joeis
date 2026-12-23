package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087891 Number of nonsquarefree terms in 3x+1 trajectory started at n.
 * @author Sean A. Irvine
 */
public class A087891 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    Z x = Z.valueOf(++mN);
    long cnt = 1 - Predicates.SQUARE_FREE.iverson(x);
    while (!x.isOne()) {
      x = Functions.COLLATZ.z(x);
      if (!Predicates.SQUARE_FREE.is(x)) {
        ++cnt;
      }
    }
    return Z.valueOf(cnt);
  }
}
