package irvine.oeis.a348;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A348664 Numbers whose binary expansion is not rich.
 * @author Gregory Morse
 */
public class A348664 extends FilterSequence {

  private static boolean is(final Z n) {
    final String s = n.toString(2);
    final HashSet<String> seen = new HashSet<>();
    for (int i = 0; i < s.length(); ++i) {
      for (int j = i + 1; j <= s.length(); ++j) {
        final String t = s.substring(i, j);
        if (t.contentEquals(new StringBuilder(t).reverse())) {
          seen.add(t);
        }
      }
    }
    return seen.size() < s.length();
  }

  /** Construct the sequence. */
  public A348664() {
    super(1, new A000027(), A348664::is);
  }
}
