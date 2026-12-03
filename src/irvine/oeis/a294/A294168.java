package irvine.oeis.a294;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.FactorialFractions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A294168 Irregular triangle read by rows in which row n contains significant digits after the radix point for unit fractions 1/n expanded in factorial base.
 * @author Gregory Morse
 */
public class A294168 extends Sequence1 {

  private Z mDenominator = Z.ZERO;
  private Iterator<Z> mDigits = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mDigits.hasNext()) {
      mDenominator = mDenominator.add(1);
      mDigits = Z.ONE.equals(mDenominator)
        ? Collections.singletonList(Z.ZERO).iterator()
        : FactorialFractions.reciprocalDigits(mDenominator).iterator();
    }
    return mDigits.next();
  }
}
