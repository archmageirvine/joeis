package irvine.oeis.a029;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

import java.util.function.IntFunction;

/**
 * A029722 Smallest positive integer containing the n-th letter of the alphabet (in US English), or -1 if no such integer exists.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A029722 extends FiniteSequence {

  /** Standard English alphabet. */
  protected static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

  /**
   * Construct the sequence.
   * @param names names of small numbers
   * @param min first integer to consider
   * @param alphabet letters in order
   * @param scales names of successive powers of 1000
   */
  protected A029722(final IntFunction<String> names, final int min, final String alphabet, final String... scales) {
    super(1, FINITE, new Z[0]);
    final Z[] first = new Z[alphabet.length()];
    for (int n = min; n <= 100; ++n) {
      record(alphabet, first, names.apply(n), Z.valueOf(n));
    }
    for (int k = 0; k < scales.length; ++k) {
      record(alphabet, first, scales[k], Z.TEN.pow(3 * (k + 1)));
    }
    for (final Z t : first) {
      add(t == null ? Z.NEG_ONE : t);
    }
  }

  private static void record(final String alphabet, final Z[] first, final String word, final Z n) {
    for (int k = 0; k < word.length(); ++k) {
      final int pos = alphabet.indexOf(word.charAt(k));
      if (pos >= 0 && first[pos] == null) {
        first[pos] = n;
      }
    }
  }

  /**
   * Construct the English version.
   * @param min first integer to consider
   */
  protected A029722(final int min) {
    this(English.SINGLETON::toText, min, ALPHABET, "thousand", "million", "billion", "trillion", "quadrillion", "quintillion", "sextillion", "septillion", "octillion");
  }

  /** Construct the sequence. */
  public A029722() {
    this(1);
  }
}
