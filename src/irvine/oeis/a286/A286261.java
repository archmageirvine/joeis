package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A286261 Numbers whose binary expansion is not a cubefree string.
 * @author Gregory Morse
 */
public class A286261 extends FilterSequence {

  static boolean hasCube(final Z n) {
    final String s = n.toString(2);
    for (int k = 1; 3 * k <= s.length(); ++k) {
      for (int i = 0; i + 3 * k <= s.length(); ++i) {
        if (s.regionMatches(i, s, i + k, 2 * k)) {
          return true;
        }
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A286261() {
    super(1, new A000027(), A286261::hasCube);
  }
}
