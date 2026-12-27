package irvine.oeis.a282;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a281.A281863;

/**
 * A282622 Number of digits of the representation of n in the alternating sexagesimal-decimal number system.
 * @author Gregory Morse
 */
public class A282622 extends Sequence1 {

  private final A281863 mPowers = new A281863();
  private Z mNext = mPowers.next();
  private Z mN = Z.ZERO;
  private int mDigits = 0;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.equals(mNext)) {
      ++mDigits;
      mNext = mPowers.next();
    }
    return Z.valueOf(mDigits);
  }
}
