package irvine.oeis.a072;

import java.util.TreeMap;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A072991 Numbers 1 through 10 in alphabetical order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A072991 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param first least number
   * @param last greatest number
   * @param spelling number to sorting key
   */
  protected A072991(final int offset, final int first, final int last, final IntFunction<String> spelling) {
    super(offset, FINITE, new Z[0]);
    final TreeMap<String, Z> words = new TreeMap<>();
    for (int n = first; n <= last; ++n) {
      words.put(spelling.apply(n), Z.valueOf(n));
    }
    for (final Z n : words.values()) {
      add(n);
    }
  }

  /** Construct the sequence. */
  public A072991() {
    this(1, 1, 10, English.SINGLETON::toText);
  }
}
