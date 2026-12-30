package irvine.oeis.a378;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A378106 Lexicographically earliest sequence of distinct positive integers such that among two consecutive terms, the least term divides a positive number whose decimal expansion appears in that of the other term.
 * @author Gregory Morse
 */
public class A378106 extends Sequence1 {

  private final boolean mDivisors;
  private final Set<Z> mUsed = new HashSet<>();
  private Z mA = null;

  /**
   * Construct the sequence.
   * @param divisors allow divisors of substrings in either direction
   */
  protected A378106(final boolean divisors) {
    mDivisors = divisors;
  }

  /** Construct the sequence. */
  public A378106() {
    this(true);
  }

  private boolean containsMultiple(final Z n) {
    final String s = n.toString();
    for (int i = 0; i < s.length(); ++i) {
      for (int j = i + 1; j <= s.length(); ++j) {
        final Z t = new Z(s.substring(i, j));
        if (t.signum() > 0 && t.mod(mA).isZero()) {
          return true;
        }
      }
    }
    return false;
  }

  private Z advance() {
    final String s = mA.toString();
    Z best = mA;
    for (int i = 0; i < s.length(); ++i) {
      for (int j = i + 1; j <= s.length(); ++j) {
        final Z t = new Z(s.substring(i, j));
        if (t.signum() > 0) {
          if (mDivisors) {
            for (final Z d : Jaguar.factor(t).divisors()) {
              if (d.compareTo(best) < 0 && !mUsed.contains(d)) {
                best = d;
              }
            }
          } else if (t.compareTo(best) < 0 && !mUsed.contains(t)) {
            best = t;
          }
        }
      }
    }
    if (best.compareTo(mA) < 0) {
      return best;
    }
    // A proper decimal substring is less than half the number.
    Z next = mA.multiply2();
    while (mUsed.contains(next) || (mDivisors && !containsMultiple(next))) {
      next = next.add(mDivisors ? Z.ONE : mA);
    }
    return next;
  }

  @Override
  public Z next() {
    mA = mA == null ? Z.ONE : advance();
    mUsed.add(mA);
    return mA;
  }
}
