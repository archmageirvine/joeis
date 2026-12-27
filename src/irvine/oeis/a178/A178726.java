package irvine.oeis.a178;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A178726 Smallest nonnegative integer whose English name has no letters in common with the English name of the previous term (starting with 0).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178726 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param start initial value
   */
  protected A178726(final int start) {
    super(1, FINITE, Z.valueOf(start));
    final BitSet used = new BitSet();
    used.set(start);
    int previous = start;
    // The final name "two thousand" rules out all larger numbers:
    // each contains "thousand" or a higher scale ending in "-illion".
    while (true) {
      final String name = English.SINGLETON.toRawText(previous);
      int n = 0;
      while (n <= 2000 && (used.get(n) || English.SINGLETON.toRawText(n).chars().anyMatch(c -> name.indexOf(c) >= 0))) {
        ++n;
      }
      if (n > 2000) {
        return;
      }
      used.set(n);
      add(Z.valueOf(n));
      previous = n;
    }
  }

  /** Construct the sequence. */
  public A178726() {
    this(0);
  }
}
