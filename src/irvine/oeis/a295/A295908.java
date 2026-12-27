package irvine.oeis.a295;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/**
 * A295908 Triangle in which n-th row lists divisors d of n such that n/d is squarefree.
 * @author Gregory Morse
 */
public class A295908 extends Sequence1 {

  private long mN = 0;
  private Iterator<Z> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = Arrays.stream(Jaguar.factor(++mN).divisorsSorted())
        .filter(d -> Jaguar.factor(Z.valueOf(mN).divide(d)).isSquareFree()).iterator();
    }
    return mRow.next();
  }
}
