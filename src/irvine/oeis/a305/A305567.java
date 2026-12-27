package irvine.oeis.a305;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/**
 * A305567 Irregular triangle where T(n,k) is the number of finite sets of positive integers with least common multiple n and greatest common divisor k, where k runs over all divisors of n.
 * @author Gregory Morse
 */
public class A305567 extends Sequence1 {

  private long mN = 0;
  private Iterator<Z> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      final long n = ++mN;
      mRow = Arrays.stream(Jaguar.factor(n).divisorsSorted()).map(k -> A305564.count(n / k.longValueExact())).iterator();
    }
    return mRow.next();
  }
}
