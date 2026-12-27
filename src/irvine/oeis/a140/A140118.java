package irvine.oeis.a140;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A140118 Extrapolation for (n + 1)-st odd prime made by fitting least-degree polynomial to first n odd primes.
 * @author Gregory Morse
 */
public class A140118 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final List<Z> mDifferences = new ArrayList<>();
  private long mP = 2;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    Z difference = Z.valueOf(mP);
    Z predicted = difference;
    // The next polynomial value is the sum of the final backward differences.
    for (int j = 0; j < mDifferences.size(); ++j) {
      difference = difference.subtract(mDifferences.set(j, difference));
      predicted = predicted.add(difference);
    }
    mDifferences.add(difference);
    return predicted;
  }
}
