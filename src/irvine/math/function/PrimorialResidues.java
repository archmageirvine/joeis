package irvine.math.function;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Chinese remainder coordinates packed into primorial digits.
 * @author Gregory Morse
 */
public final class PrimorialResidues {

  private PrimorialResidues() { }

  /**
   * Pack the residues modulo the first width primes into primorial digits.
   * @param width number of coordinates
   * @param n integer whose residues are encoded
   * @return packed value
   */
  public static Z encode(final int width, final Z n) {
    final Fast prime = new Fast();
    Z result = Z.ZERO;
    Z p = Z.TWO;
    Z weight = Z.ONE;
    for (int k = 0; k < width; ++k) {
      result = result.add(n.mod(p).multiply(weight));
      weight = weight.multiply(p);
      p = prime.nextPrime(p);
    }
    return result;
  }

  /**
   * Unpack the primorial digits as residues and solve by CRT.
   * @param width number of coordinates
   * @param n packed value
   * @return least nonnegative solution
   */
  public static Z decode(final int width, final Z n) {
    final Fast prime = new Fast();
    final Z[] residues = new Z[width];
    final Z[] moduli = new Z[width];
    Z value = n;
    Z p = Z.TWO;
    for (int k = 0; k < width; ++k) {
      final Z[] qr = value.divideAndRemainder(p);
      value = qr[0];
      residues[k] = qr[1];
      moduli[k] = p;
      p = prime.nextPrime(p);
    }
    return ZUtils.chineseRemainderTheorem(residues, moduli);
  }
}
