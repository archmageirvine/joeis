package irvine.oeis.a036;

import java.util.TreeMap;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A036747 The numbers 0-100 in English lexicographic order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A036747 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param spelling name of each number
   */
  protected A036747(final int offset, final IntFunction<String> spelling) {
    super(offset, FINITE, new Z[0]);
    final TreeMap<String, Z> words = new TreeMap<>();
    for (int n = 0; n <= 100; ++n) {
      words.put(spelling.apply(n), Z.valueOf(n));
    }
    words.values().forEach(this::add);
  }

  /** Construct the sequence. */
  public A036747() {
    this(0, English.SINGLETON::toText);
  }
}
