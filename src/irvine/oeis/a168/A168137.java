package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * A168137 a(n) is the smallest number whose American English name contains n distinct letters of the alphabet; 3 &lt;= n &lt;= 23.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A168137 extends FiniteSequence {

  private static int mask(final String s) {
    int mask = 0;
    for (int k = 0; k < s.length(); ++k) {
      final char c = s.charAt(k);
      if (c >= 'a' && c <= 'z') {
        mask |= 1 << (c - 'a');
      }
    }
    return mask;
  }

  /** Construct the sequence. */
  public A168137() {
    super(3, FINITE, new Z[0]);
    final Z[] first = new Z[24]; // No j, k or z in positive numbers
    first[Integer.bitCount(mask("zero"))] = Z.ZERO;
    final int[] digits = new int[1000];
    for (int k = 1; k < digits.length; ++k) {
      digits[k] = mask(English.SINGLETON.toText(k).replace("and ", ""));
    }
    // Keep only the smallest suffix for each set of letters, in increasing order.
    Map<Integer, Z> suffixes = new LinkedHashMap<>();
    suffixes.put(0, Z.ZERO);
    Z place = Z.ONE;
    for (final String scale : new String[] {"", "thousand", "million", "billion", "trillion", "quadrillion", "quintillion", "sextillion", "septillion", "octillion"}) {
      final int unit = mask(scale);
      final Map<Integer, Z> next = new LinkedHashMap<>(suffixes);
      final Set<Integer> prefixes = new HashSet<>();
      for (int k = 1; k < digits.length && first[23] == null; ++k) {
        final int prefix = digits[k] | unit;
        if (prefixes.add(prefix)) {
          final Z high = place.multiply(k);
          for (final Map.Entry<Integer, Z> e : suffixes.entrySet()) {
            final int letters = prefix | e.getKey();
            if (!next.containsKey(letters)) {
              final Z number = high.add(e.getValue());
              next.put(letters, number);
              final int count = Integer.bitCount(letters);
              if (first[count] == null) {
                first[count] = number;
              }
            }
          }
        }
      }
      suffixes = next;
      place = place.multiply(1000);
    }
    for (int k = 3; k < first.length; ++k) {
      add(first[k]);
    }
  }
}
