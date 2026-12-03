package irvine.oeis.a391;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A391937 Numbers k such that A276086(k) = A391936(k).
 * @author Gregory Morse
 */
public class A391937 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final PrimorialFixedPoints mFixed = new PrimorialFixedPoints();
  private final List<Z> mCandidates = new ArrayList<>();
  private final List<Z> mRadices = new ArrayList<>();
  private Z mGreatestRadix = Z.ONE;
  private Z mBound = Z.ONE;
  private Iterator<Z> mTerms = Collections.singleton(Z.ZERO).iterator();

  // Decode only valid exponent vectors of the current original digit width.
  private Z decode(final Z word) {
    Z rest = word;
    Z weight = Z.ONE;
    Z value = Z.ZERO;
    long exponent = 0;
    for (final Z p : mRadices) {
      exponent = 0;
      while (rest.mod(p).isZero()) {
        rest = rest.divide(p);
        if (p.equals(Z.valueOf(++exponent))) {
          return null;
        }
      }
      value = value.add(weight.multiply(exponent));
      weight = weight.multiply(p);
    }
    return rest.isOne() && exponent != 0 ? value : null;
  }

  private void advance() {
    mGreatestRadix = mPrime.nextPrime(mGreatestRadix);
    mRadices.add(mGreatestRadix);
    // The largest possible prime product for the current original width.
    mBound = mBound.multiply(mGreatestRadix.pow(mGreatestRadix.subtract(1)));
    while (mFixed.modulus().compareTo(mBound) <= 0) {
      final Z low = mFixed.modulus();
      for (final Z fixed : mFixed.advance()) {
        if (fixed.compareTo(low) >= 0) {
          mCandidates.add(fixed);
        }
      }
    }
    final TreeSet<Z> terms = new TreeSet<>();
    for (final Z word : mCandidates) {
      if (word.compareTo(mGreatestRadix) >= 0 && word.compareTo(mBound) <= 0) {
        final Z value = decode(word);
        if (value != null) {
          terms.add(value);
        }
      }
    }
    mTerms = terms.iterator();
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      advance();
    }
    return mTerms.next();
  }
}
