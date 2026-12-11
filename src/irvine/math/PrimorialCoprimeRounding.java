package irvine.math;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Nearest indices whose primorial-base exponent encoding is coprime to a given integer.
 * @author Gregory Morse
 */
public final class PrimorialCoprimeRounding {
  private PrimorialCoprimeRounding() { }

  /**
   * Round a nonnegative integer to such an index without scanning intervening integers.
   * A digit must be zero precisely when its prime radix divides the input.
   * @param n nonnegative input
   * @param upward round toward larger indices if true, toward smaller indices otherwise
   * @return the nearest suitable index on the specified side
   */
  public static Z round(final Z n, final boolean upward) {
    Z quotient = n;
    Z place = Z.ONE;
    Z radix = Z.TWO;
    Z lowerDigits = Z.ZERO;
    Z lower = n;
    Z upper = null;
    boolean bad = false;
    int primeIndex = 1;
    while (!quotient.isZero()) {
      final Z[] qr = quotient.divideAndRemainder(radix);
      final Z d = qr[1];
      final Z nextPlace = place.multiply(radix);
      final boolean free = !n.mod(radix).isZero();
      if (!free && !d.isZero()) {
        bad = true;
        if (upward) {
          upper = null; // A more significant forbidden digit invalidates earlier carries.
        } else {
          lower = qr[0].multiply(nextPlace).add(lowerDigits);
        }
      } else if (free) {
        if (upward) {
          if (bad && upper == null && d.add(1).compareTo(radix) < 0) {
            upper = qr[0].multiply(nextPlace).add(d.add(1).multiply(place));
          }
        } else {
          lowerDigits = lowerDigits.add(radix.subtract(1).multiply(place));
        }
      }
      quotient = qr[0];
      place = nextPlace;
      radix = Functions.PRIME.z(++primeIndex);
    }
    if (!upward || !bad) {
      return upward ? n : lower;
    }
    if (upper != null) {
      return upper;
    }
    while (n.mod(radix).isZero()) {
      place = place.multiply(radix);
      radix = Functions.PRIME.z(++primeIndex);
    }
    return place;
  }
}
