package irvine.oeis.a196;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a000.A000332;

/**
 * A196569 Binomial coefficients of the form C(n, 4) that is a concatenation of binomial coefficients of the form C(n, 4).
 * @author Georg Fischer
 */
public class A196569 extends CachedSequence {

  private final A000332 mBinom = new A000332();
  private final Set<String> mParts = new HashSet<>();

  /** Construct the sequence. */
  public A196569() {
    super(1);
  }

  private boolean split(final String s) {
    final boolean[] reachable = new boolean[s.length() + 1];
    reachable[0] = true;
    for (int i = 0; i < s.length(); ++i) {
      if (reachable[i]) {
        for (int j = i + 1; j <= s.length(); ++j) {
          if (mParts.contains(s.substring(i, j))) {
            reachable[j] = true;
          }
        }
      }
    }
    return reachable[s.length()];
  }

  @Override
  protected Z compute(final Z n) {
    if (n.signum() <= 0) {
      throw new IllegalArgumentException();
    }
    if (n.compareTo(Z.ONE) > 0) {
      a(n.subtract(1));
    }
    while (true) {
      final Z t = mBinom.next();
      final String s = t.toString();
      // Only smaller coefficients are available, so a split uses at least two parts.
      final boolean ok = s.length() > 1 && split(s);
      mParts.add(s);
      if (ok) {
        return t;
      }
    }
  }
}
