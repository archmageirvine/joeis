package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Direct evaluations of the two totient and divisor-sum compositions.
 * @author Gregory Morse
 */
public final class PhiSigmaFunctions {

  private PhiSigmaFunctions() {
  }

  /**
   * Compose Euler's totient with the divisor sum.
   * @param n input
   * @return phi(sigma(n))
   */
  public static Z phiSigma(final Z n) {
    return Functions.PHI.z(Functions.SIGMA1.z(n));
  }

  /**
   * Compose the divisor sum with Euler's totient.
   * @param n input
   * @return sigma(phi(n))
   */
  public static Z sigmaPhi(final Z n) {
    return n.isZero() ? Z.ZERO : Functions.SIGMA1.z(Functions.PHI.z(n));
  }

  /**
   * Compare phi(sigma(n)) with phi(n).
   * @param n positive input
   * @return the sign of the comparison
   */
  public static int compareTotients(final Z n) {
    return phiSigma(n).compareTo(Functions.PHI.z(n));
  }
}
