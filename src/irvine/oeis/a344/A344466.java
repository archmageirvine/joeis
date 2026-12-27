package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a092.A092518;
import java.util.TreeSet;

/**
 * A344466 Primes that occur as p + (digit product of p) for p in A092518.
 * @author Gregory Morse
 */
public class A344466 extends Sequence1 {

  private final A092518 mSource = new A092518();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mP = mSource.next();

  @Override
  public Z next() {
    while (mPending.isEmpty() || mP.compareTo(mPending.first()) <= 0) {
      mPending.add(mP.add(Functions.DIGIT_PRODUCT.z(10, mP)));
      mP = mSource.next();
    }
    return mPending.pollFirst();
  }
}
