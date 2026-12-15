package irvine.oeis;

/**
 * Discrete logarithms of the nonzero residues modulo a prime.
 * @author Gregory Morse
 */
public class DiscreteLogarithms extends FiniteSequence {

  private static int[] logs(final int base, final int prime) {
    if (prime < 2 || base < 1 || base >= prime) {
      throw new IllegalArgumentException();
    }
    final int[] logs = new int[prime - 1];
    long r = 1;
    for (int k = 0; k < logs.length; ++k) {
      if (r == 0 || (k > 0 && r == 1)) {
        throw new IllegalArgumentException();
      }
      logs[(int) r - 1] = k;
      r = r * base % prime;
    }
    if (r != 1) {
      throw new IllegalArgumentException();
    }
    return logs;
  }

  /**
   * Construct the logarithms in order of increasing residue.
   * @param base primitive root modulo the prime
   * @param prime modulus
   */
  public DiscreteLogarithms(final int base, final int prime) {
    super(1, FINITE, logs(base, prime));
  }
}
