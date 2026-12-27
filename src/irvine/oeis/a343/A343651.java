package irvine.oeis.a343;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.DivisorPairFunctions;
import java.util.Collections;
import java.util.Iterator;

/**
 * A343651 Irregular triangle T(n, k), n &gt; 0, k = 1..A343650(n), read by rows; the n-th row lists the divisors d of n such that the product d * (n/d) can be computed without carries in binary.
 * @author Gregory Morse
 */
public class A343651 extends Sequence1 {

  private long mN = 0;
  private Iterator<Z> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = DivisorPairFunctions.carryFree(++mN, Jaguar.factor(mN).divisorsSorted()).iterator();
    }
    return mRow.next();
  }
}
