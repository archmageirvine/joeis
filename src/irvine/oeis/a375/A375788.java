package irvine.oeis.a375;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a002.A002182;

/**
 * A375788 Prime numbers such that the product of their digits is a highly composite number.
 * @author Gregory Morse
 */
public class A375788 extends Sequence1 {

  private final Set<Z> mHighlyComposite = new HashSet<>();
  private final A002182 mRecords = new A002182();
  private final A000040 mPrimes = new A000040();
  private Z mLast = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrimes.next();
      final Z product = Functions.DIGIT_PRODUCT.z(p);
      while (mLast.compareTo(product) < 0) {
        mLast = mRecords.next();
        mHighlyComposite.add(mLast);
      }
      if (mHighlyComposite.contains(product)) {
        return p;
      }
    }
  }
}
