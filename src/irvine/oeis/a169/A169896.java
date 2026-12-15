package irvine.oeis.a169;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A169896
 * @author Gregory Morse
 */
public class A169896 extends Sequence1 {

  private long mN = 0;
  private Iterator<Long> mDivisors = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mDivisors.hasNext()) {
      mDivisors = A169891.divisors(++mN).navigableKeySet().iterator();
    }
    return Z.valueOf(mDivisors.next());
  }
}
