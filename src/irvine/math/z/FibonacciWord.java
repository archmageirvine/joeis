package irvine.math.z;

/**
 * Statistics of digit words in the Fibonacci number system.
 * @author Gregory Morse
 */
public final class FibonacciWord {

  private FibonacciWord() { }

  /**
   * Distance in the tree of canonical representations, with the empty word above 1.
   * @param m first nonnegative integer
   * @param n second nonnegative integer
   * @return the number of edges between their words
   */
  public static Z distance(final Z m, final Z n) {
    final Z a = Zeckendorf.encode(m);
    final Z b = Zeckendorf.encode(n);
    final int common = Math.min(a.bitLength(), b.bitLength());
    final int extraA = a.bitLength() - common;
    final int extraB = b.bitLength() - common;
    final int differing = a.shiftRight(extraA).xor(b.shiftRight(extraB)).bitLength();
    return Z.valueOf(extraA + (long) extraB + 2L * differing);
  }

  /**
   * Evaluate a digit polynomial at -1.
   * @param word polynomial coefficients represented by bits
   * @return the polynomial value
   */
  public static Z atMinusOne(final Z word) {
    return Z.valueOf(Zeckendorf.indices(word).map(k -> (k & 1) == 0 ? 1 : -1).sum());
  }

  /**
   * Test divisibility of a digit polynomial by x squared plus one.
   * @param word polynomial coefficients represented by bits
   * @return true if divisible
   */
  public static boolean dividesByCyclotomic4(final Z word) {
    int real = 0;
    int imaginary = 0;
    for (int k = 0; k < word.bitLength(); ++k) {
      if (word.testBit(k)) {
        final int sign = (k & 2) == 0 ? 1 : -1;
        if ((k & 1) == 0) {
          real += sign;
        } else {
          imaginary += sign;
        }
      }
    }
    return real == 0 && imaginary == 0;
  }
}
