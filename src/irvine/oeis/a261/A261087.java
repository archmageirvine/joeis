package irvine.oeis.a261;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence1;

/**
 * A261087 Primes p for which A155043(p) &lt; A155043(prevprime(p)), where A155043 gives the number of steps needed to reach zero when repeatedly applying the map that replaces k with k - A000005(k).
 * @author Gregory Morse
 */
public class A261087 extends Sequence1 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();
  private final Fast mPrime = new Fast();
  private int mP = 1;
  private int mPrevious;

  @Override
  public Z next() {
    while (true) {
      mP = Math.toIntExact(mPrime.nextPrime(mP));
      final int previous = mPrevious;
      mPrevious = mTree.depth(mP);
      if (mPrevious < previous) {
        return Z.valueOf(mP);
      }
    }
  }
}
