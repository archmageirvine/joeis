package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiPredicate;

import irvine.math.z.Z;

/**
 * Greedily concatenate distinct positive integers avoiding a digit triple.
 * @author Gregory Morse
 */
public class GreedyDigitTriples extends Sequence1 {

  private final BiPredicate<Integer, Integer> mLeft;
  private final BiPredicate<Integer, Integer> mRight;
  private final Set<String> mUsed = new HashSet<>();
  private final Map<Integer, String> mLast = new HashMap<>();
  private int mD = -1;
  private int mE = -1;

  /**
   * Construct a sequence avoiding simultaneous comparisons on consecutive digits.
   * @param left comparison of the first and second digits
   * @param right comparison of the second and third digits
   */
  protected GreedyDigitTriples(final BiPredicate<Integer, Integer> left, final BiPredicate<Integer, Integer> right) {
    mLeft = left;
    mRight = right;
  }

  private boolean allowed(final int d, final int e, final int f) {
    return d < 0 || !mLeft.test(d, e) || !mRight.test(e, f);
  }

  // A term must leave a possible nonzero leading digit for the next term.
  private boolean extendible(final int d, final int e) {
    for (int f = 1; f <= 9; ++f) {
      if (allowed(d, e, f)) {
        return true;
      }
    }
    return false;
  }

  private String search(final int d, final int e, final char[] digits, final int pos, final String lower) {
    if (pos == digits.length) {
      final String s = new String(digits);
      return !mUsed.contains(s) && extendible(d, e) ? s : null;
    }
    final int start = lower == null ? (pos == 0 ? 1 : 0) : lower.charAt(pos) - '0';
    for (int f = start; f <= 9; ++f) {
      if (allowed(d, e, f)) {
        digits[pos] = (char) ('0' + f);
        final String s = search(e, f, digits, pos + 1, f == start ? lower : null);
        if (s != null) {
          return s;
        }
      }
    }
    return null;
  }

  @Override
  public Z next() {
    // At the same two-digit suffix all smaller candidates remain unavailable.
    final int key = 10 * mD + mE;
    final String lower = mLast.get(key);
    int length = lower == null ? 1 : lower.length();
    String s = search(mD, mE, new char[length], 0, lower);
    while (s == null) {
      s = search(mD, mE, new char[++length], 0, null);
    }
    mLast.put(key, s);
    mUsed.add(s);
    for (int i = 0; i < s.length(); ++i) {
      mD = mE;
      mE = s.charAt(i) - '0';
    }
    return new Z(s);
  }
}
