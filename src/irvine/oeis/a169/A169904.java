package irvine.oeis.a169;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A169904 Carryless squares of carryless primes (cf. A169887).
 * @author Gregory Morse
 */
public class A169904 extends Sequence1 {

  private final A169887 mPrimes = new A169887();
  private Z mP = mPrimes.next();
  private Iterator<Z> mValues = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mValues.hasNext()) {
      final int length = mP.toString().length();
      final TreeSet<Z> block = new TreeSet<>();
      // Nonzero decimal leading digits have nonzero squares mod 10.
      do {
        block.add(CarrylessDigitArithmetic.decimalPower(mP, 2));
        mP = mPrimes.next();
      } while (mP.toString().length() == length);
      mValues = block.iterator();
    }
    return mValues.next();
  }
}
