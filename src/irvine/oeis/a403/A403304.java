package irvine.oeis.a403;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403304 a(n) is the smallest cube which has exactly n permutations of its digits which are also distinct cubes.
 * @author Sean A. Irvine
 */
public class A403304 extends Sequence1 {

  // After Pontus von Br&ouml;mssen

  private Z mK = Z.ZERO;
  private int mDigits = 1;
  private int mN = 0;

  // Digit signature -> number of occurrences in current digit-length group.
  private final Map<String, Integer> mCounter = new LinkedHashMap<>();

  // Digit signature -> first cube root having that signature.
  private final Map<String, Z> mMin = new HashMap<>();

  // Frequency -> smallest cube root encountered with that frequency.
  private final Map<Integer, Z> mA = new HashMap<>();

  /**
   * Return the sorted decimal digits of a number.
   * @param n number
   * @return digit signature
   */
  private static String signature(final Z n) {
    final char[] s = n.toString().toCharArray();
    Arrays.sort(s);
    return new String(s);
  }

  @Override
  public Z next() {
    while (true) {
      // Return the next available term.
      final Z v = mA.get(++mN);
      if (v != null) {
        return v.pow(3);
      }
      --mN;

      // Advance to the next cube.
      mK = mK.add(1);
      final Z cube = mK.pow(3);
      final String s = signature(cube);
      final int digits = s.length();

      // Have we reached a new digit-length group?
      if (digits > mDigits) {
        // Record the first root associated with each frequency.
        for (final Map.Entry<String, Integer> e : mCounter.entrySet()) {
          mA.putIfAbsent(e.getValue(), mMin.get(e.getKey()));
        }

        mCounter.clear();
        mMin.clear();
        mDigits = digits;
      }

      // Process the current cube.
      mCounter.merge(s, 1, Integer::sum);
      mMin.putIfAbsent(s, mK);
    }
  }
}
