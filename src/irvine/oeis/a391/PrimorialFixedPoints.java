package irvine.oeis.a391;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Prefix lifting for fixed points of the CRT packing permutation.
 * @author Gregory Morse
 */
final class PrimorialFixedPoints {

  private final Fast mPrime = new Fast();
  private Z mP = Z.ONE;
  private Z mModulus = Z.ONE;
  private List<Z> mPoints = Collections.singletonList(Z.ZERO);

  Z modulus() {
    return mModulus;
  }

  List<Z> advance() {
    mP = mPrime.nextPrime(mP);
    final Z coefficient = Z.ONE.subtract(mModulus).mod(mP);
    final Z inverse = coefficient.isZero() ? Z.ZERO : coefficient.modInverse(mP);
    final List<Z> points = new ArrayList<>();
    for (final Z x : mPoints) {
      // The new digit d is fixed exactly when (1-P)*d = x (mod p).
      // Higher positions cannot change any earlier residue.
      if (coefficient.isZero()) {
        if (x.mod(mP).isZero()) {
          for (Z d = Z.ZERO; d.compareTo(mP) < 0; d = d.add(1)) {
            points.add(x.add(mModulus.multiply(d)));
          }
        }
      } else {
        points.add(x.add(mModulus.multiply(x.mod(mP).multiply(inverse).mod(mP))));
      }
    }
    mPoints = points;
    mModulus = mModulus.multiply(mP);
    return mPoints;
  }
}
