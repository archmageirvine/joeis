package irvine.oeis.a168;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A168612 In binary starting with 1, prepend a 1 and as few 0's as required such that the new number is relatively prime to all previous in sequence. Thus binary 1, 11, 111, 10111, 110111, 100110111, 1100110111, 11100110111.
 * @author Gregory Morse
 */
public class A168612 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private Z mA = Z.ZERO;

  private boolean coprime(final Z candidate) {
    for (final Z t : mTerms) {
      if (!t.gcd(candidate.mod(t)).equals(Z.ONE)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    Z bit = Z.ONE.shiftLeft(mA.bitLength());
    while (!coprime(mA.add(bit))) {
      bit = bit.multiply2();
    }
    mA = mA.add(bit);
    mTerms.add(mA);
    return mA;
  }
}
