package irvine.oeis.a402;

import java.util.ArrayList;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025487;

/**
 * A402838 Intersection of A025487 and A060735.
 * @author Gregory Morse
 */
public class A402838 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final A025487 mSignatures = new A025487();
  private final ArrayList<Z> mMultipliers = new ArrayList<>();
  private Z mP = Z.TWO;
  private Z mPrimorial = Z.ONE;
  private Z mNextMultiplier = mSignatures.next();
  private int mN = 0;

  @Override
  public Z next() {
    // In each primorial block, the valid multipliers are exactly the
    // least representatives of prime signatures below the next prime.
    while (mN == mMultipliers.size()) {
      if (mNextMultiplier.compareTo(mP) < 0) {
        mMultipliers.add(mNextMultiplier);
        mNextMultiplier = mSignatures.next();
      } else {
        mPrimorial = mPrimorial.multiply(mP);
        mP = mPrime.nextPrime(mP);
        mN = 0;
      }
    }
    return mPrimorial.multiply(mMultipliers.get(mN++));
  }
}
